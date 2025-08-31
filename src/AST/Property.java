package AST;

public class Property extends ASTNode {
    private String key,colon;
    private ValueOfProperty value;

    public Property() {
        super("property");

    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getColon() {
        return colon;
    }

    public void setColon(String colon) {
        this.colon = colon;
    }

    public void setValue(ValueOfProperty value) {
        this.value = value;
    }

    // Getters and Setters
    public String getKey() {
        return key;
    }

    public ValueOfProperty getValue() {
        return value;
    }

    @Override
    public String toString() {
        return key + ": " + value;
    }
}