package compiler;

public class VariableInfo {

    public enum Role {
        INPUT,
        OUTPUT,
        LOCAL
    }

    private final String name;
    private final Role role;
    private String type;

    public VariableInfo(String name, Role role, String type) {
        this.name = name;
        this.role = role;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public Role getRole() {
        return role;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return name + " (" + role + ", " + type + ")";
    }
}