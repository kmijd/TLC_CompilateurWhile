package compiler;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SymbolTable {

    private final Map<String, FunctionInfo> functions = new LinkedHashMap<>();
    private final List<String> errors = new ArrayList<>();

    public boolean addFunction(FunctionInfo function) {
        if (function == null) {
            addError("Tentative d'ajout d'une fonction nulle.");
            return false;
        }
        if (functions.containsKey(function.getName())) {
            addError("Fonction déjà définie : " + function.getName());
            return false;
        }
        functions.put(function.getName(), function);
        return true;
    }

    public FunctionInfo getFunction(String name) {
        return functions.get(name);
    }

    public Map<String, FunctionInfo> getFunctions() {
        return functions;
    }

    public boolean hasFunction(String name) {
        return functions.containsKey(name);
    }

    public void addError(String message) {
        errors.add(message);
    }

    public List<String> getErrors() {
        return errors;
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }
}