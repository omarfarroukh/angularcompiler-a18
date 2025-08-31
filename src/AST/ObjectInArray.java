package AST;

import java.util.List;

public class ObjectInArray extends ASTNode {
    private String open_brace,close_brace;
    private List<Property> properties;

    public String getOpen_brace() {
        return open_brace;
    }

    public void setOpen_brace(String open_brace) {
        this.open_brace = open_brace;
    }

    public String getClose_brace() {
        return close_brace;
    }

    public void setClose_brace(String close_brace) {
        this.close_brace = close_brace;
    }

    public void setProperties(List<Property> properties) {
        this.properties = properties;
    }

    public ObjectInArray(String type, List<Property> properties) {
        super(type);
        this.properties = properties;
    }

    // Getters and Setters
    public List<Property> getProperties() {
        return properties;
    }

    @Override
    public String toString() {
        return properties.toString();
    }
}