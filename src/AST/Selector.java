package AST;

public class Selector extends ASTNode{
    private String value;
    private String selector;
    private String colon;

    public String getSelector() {
        return selector;
    }

    public void setSelector(String selector) {
        this.selector = selector;
    }

    public String getColon() {
        return colon;
    }

    public void setColon(String colon) {
        this.colon = colon;
    }

    public Selector() {
        super("Style");

    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Selector{" +
                "value='" + value + '\'' +
                '}';
    }
}
