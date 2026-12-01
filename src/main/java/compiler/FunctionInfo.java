package compiler;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.antlr.runtime.tree.CommonTree;

public class FunctionInfo {

    private final String name;
    private final CommonTree astNode;
    private final List<String> inputs = new ArrayList<>();
    private final List<String> outputs = new ArrayList<>();
    private final Map<String, VariableInfo> variables = new LinkedHashMap<>();

    public FunctionInfo(String name, CommonTree astNode) {
        this.name = name;
        this.astNode = astNode;
    }

    public String getName() {
        return name;
    }

    public CommonTree getAstNode() {
        return astNode;
    }

    public List<String> getInputs() {
        return inputs;
    }

    public List<String> getOutputs() {
        return outputs;
    }

    public Map<String, VariableInfo> getVariables() {
        return variables;
    }

    public void addInput(String varName) {
        if (!inputs.contains(varName)) {
            inputs.add(varName);
        }
        variables.putIfAbsent(varName, new VariableInfo(varName, VariableInfo.Role.INPUT, "ANY"));
    }

    public void addOutput(String varName) {
        if (!outputs.contains(varName)) {
            outputs.add(varName);
        }
        variables.putIfAbsent(varName, new VariableInfo(varName, VariableInfo.Role.OUTPUT, "ANY"));
    }

    public void addLocalIfAbsent(String varName) {
        variables.putIfAbsent(varName, new VariableInfo(varName, VariableInfo.Role.LOCAL, "ANY"));
    }

    public VariableInfo getVariable(String varName) {
        return variables.get(varName);
    }
}