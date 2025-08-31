package AST;

import java.util.List;

public class StyleUrls extends ASTNode{
    private String style,colon;
    private List<String> values; // The list of URLs for stylesheets
    private Array array;

    public Array getArray() {
        return array;
    }

    public void setArray(Array array) {
        this.array = array;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public String getColon() {
        return colon;
    }

    public void setColon(String colon) {
        this.colon = colon;
    }

    public StyleUrls() {
        super("StyleUrls");

    }

    public List<String> getValues() {
        return values;
    }

    public void setValues(List<String> values) {
        this.values = values;
    }

    @Override
    public String toString() {
        return "StyleUrls{" +
                "values=" + values +
                '}';
    }
}
