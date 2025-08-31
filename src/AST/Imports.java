package AST;

import java.util.List;

public class Imports extends ASTNode{
List<String> Ids;
private String imports;
private String colon;
private String open_sq,close_sq;

    public String getImports() {
        return imports;
    }

    public void setImports(String imports) {
        this.imports = imports;
    }

    public String getColon() {
        return colon;
    }

    public void setColon(String colon) {
        this.colon = colon;
    }

    public String getOpen_sq() {
        return open_sq;
    }

    public void setOpen_sq(String open_sq) {
        this.open_sq = open_sq;
    }

    public String getClose_sq() {
        return close_sq;
    }

    public void setClose_sq(String close_sq) {
        this.close_sq = close_sq;
    }

    public Imports() {
        super("imports");
    }

    public List<String> getIds() {
        return Ids;
    }

    public void setIds(List<String> ids) {
        Ids = ids;
    }
    @Override
    public String toString() {
        return "Imports { " +
                "Ids=" + (Ids != null ? Ids.toString() : "[]") +
                " }";
    }

}
