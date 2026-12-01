package compiler;

import java.util.ArrayList;
import java.util.List;

import org.antlr.runtime.tree.CommonTree;

public class SymbolTableBuilder {

    public SymbolTable build(CommonTree root) {
        SymbolTable table = new SymbolTable();
        if (root == null) {
            table.addError("AST vide : impossible de construire la table des symboles.");
            return table;
        }

        collectFunctions(root, table);

        for (FunctionInfo func : table.getFunctions().values()) {
            analyzeFunctionBody(func, table);
        }

        return table;
    }

    private void collectFunctions(CommonTree node, SymbolTable table) {
        if (node == null) {
            return;
        }
        if ("CREATE_FUNCTION".equals(node.getText())) {
            registerFunction(node, table);
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            collectFunctions((CommonTree) node.getChild(i), table);
        }
    }

    private void registerFunction(CommonTree funcNode, SymbolTable table) {
        if (funcNode.getChildCount() < 2) {
            table.addError("Déclaration de fonction mal formée dans l'AST.");
            return;
        }

        String funcName = funcNode.getChild(0).getText();
        FunctionInfo info = new FunctionInfo(funcName, funcNode);

        CommonTree defNode = (CommonTree) funcNode.getChild(1);
        if (defNode != null && "DEF".equals(defNode.getText())) {
            CommonTree inputsNode = findChildByText(defNode, "INPUTS");
            CommonTree outputsNode = findChildByText(defNode, "OUTPUTS");

            if (inputsNode != null) {
                for (int i = 0; i < inputsNode.getChildCount(); i++) {
                    info.addInput(inputsNode.getChild(i).getText());
                }
            }

            if (outputsNode != null) {
                for (int i = 0; i < outputsNode.getChildCount(); i++) {
                    info.addOutput(outputsNode.getChild(i).getText());
                }
            }
        }

        table.addFunction(info);
    }

    private void analyzeFunctionBody(FunctionInfo func, SymbolTable table) {
        CommonTree funcNode = func.getAstNode();
        if (funcNode == null || funcNode.getChildCount() < 2) {
            return;
        }

        CommonTree defNode = (CommonTree) funcNode.getChild(1);
        if (defNode == null || !"DEF".equals(defNode.getText())) {
            return;
        }

        CommonTree commandsNode = findChildByText(defNode, "LIST_COMMANDS");
        if (commandsNode != null) {
            visitNode(commandsNode, func, table);
        }
    }

    private void visitNode(CommonTree node, FunctionInfo currentFunc, SymbolTable table) {
        if (node == null) {
            return;
        }

        String label = node.getText();
        if ("ATTRIBUTION".equals(label)) {
            handleAttribution(node, currentFunc, table);
        } else if ("FOREACH".equals(label)) {
            handleForeach(node, currentFunc, table);
        } else if ("CALL".equals(label)) {
            handleCall(node, currentFunc, table);
        } else {
            if (isVariableToken(node)) {
                currentFunc.addLocalIfAbsent(label);
            }
            for (int i = 0; i < node.getChildCount(); i++) {
                visitNode((CommonTree) node.getChild(i), currentFunc, table);
            }
        }
    }

    private void handleAttribution(CommonTree attrNode, FunctionInfo currentFunc, SymbolTable table) {
        CommonTree varsNode = findChildByText(attrNode, "VARS");
        CommonTree argsNode = findChildByText(attrNode, "ARGUMENTS");

        List<String> targetVars = new ArrayList<>();
        if (varsNode != null) {
            for (int i = 0; i < varsNode.getChildCount(); i++) {
                String varName = varsNode.getChild(i).getText();
                targetVars.add(varName);
                currentFunc.addLocalIfAbsent(varName);
            }
        }

        if (argsNode != null) {
            for (int i = 0; i < argsNode.getChildCount(); i++) {
                visitNode((CommonTree) argsNode.getChild(i), currentFunc, table);
            }

            int producedValues = countProducedValues(argsNode, table);
            if (!targetVars.isEmpty() && producedValues != targetVars.size()) {
                table.addError("Dans '" + currentFunc.getName()
                        + "' : affectation de " + producedValues + " valeur(s) vers "
                        + targetVars.size() + " variable(s).");
            }
        }
    }

    private void handleForeach(CommonTree foreachNode, FunctionInfo currentFunc, SymbolTable table) {
        if (foreachNode.getChildCount() >= 1) {
            String iterVar = foreachNode.getChild(0).getText();
            currentFunc.addLocalIfAbsent(iterVar);
        }
        for (int i = 1; i < foreachNode.getChildCount(); i++) {
            visitNode((CommonTree) foreachNode.getChild(i), currentFunc, table);
        }
    }

    private void handleCall(CommonTree callNode, FunctionInfo currentFunc, SymbolTable table) {
        if (callNode.getChildCount() < 1) {
            table.addError("Dans '" + currentFunc.getName() + "' : appel de fonction invalide.");
            return;
        }

        String calledFuncName = callNode.getChild(0).getText();
        int argCount = 0;

        if (callNode.getChildCount() >= 2) {
            CommonTree listExprNode = (CommonTree) callNode.getChild(1);
            if ("LIST_EXPRESSIONS".equals(listExprNode.getText())) {
                argCount = listExprNode.getChildCount();
            } else {
                argCount = callNode.getChildCount() - 1;
            }

            for (int i = 0; i < listExprNode.getChildCount(); i++) {
                visitNode((CommonTree) listExprNode.getChild(i), currentFunc, table);
            }
        }

        FunctionInfo targetFunc = table.getFunction(calledFuncName);
        if (targetFunc == null) {
            table.addError("Dans '" + currentFunc.getName()
                    + "' : appel à la fonction non déclarée '" + calledFuncName + "'.");
        } else if (targetFunc.getInputs().size() != argCount) {
            table.addError("Dans '" + currentFunc.getName()
                    + "' : appel à '" + calledFuncName + "' avec " + argCount
                    + " argument(s), attendu " + targetFunc.getInputs().size() + ".");
        }
    }

    private int countProducedValues(CommonTree argsNode, SymbolTable table) {
        int total = 0;
        for (int i = 0; i < argsNode.getChildCount(); i++) {
            CommonTree exprNode = (CommonTree) argsNode.getChild(i);
            String directCallName = extractDirectCallName(exprNode);
            if (directCallName != null) {
                FunctionInfo called = table.getFunction(directCallName);
                total += (called != null && !called.getOutputs().isEmpty())
                        ? called.getOutputs().size()
                        : 1;
            } else {
                total += 1;
            }
        }
        return total;
    }

    private String extractDirectCallName(CommonTree node) {
        if (node == null) {
            return null;
        }
        if ("CALL".equals(node.getText()) && node.getChildCount() >= 1) {
            return node.getChild(0).getText();
        }
        if ("VALUE".equals(node.getText()) && node.getChildCount() == 1) {
            return extractDirectCallName((CommonTree) node.getChild(0));
        }
        return null;
    }

    private boolean isVariableToken(CommonTree node) {
        String text = node.getText();
        if (text == null || text.isEmpty()) {
            return false;
        }
        return Character.isUpperCase(text.charAt(0));
    }

    private CommonTree findChildByText(CommonTree parent, String targetText) {
        if (parent == null) {
            return null;
        }
        for (int i = 0; i < parent.getChildCount(); i++) {
            CommonTree child = (CommonTree) parent.getChild(i);
            if (targetText.equals(child.getText())) {
                return child;
            }
        }
        return null;
    }
}