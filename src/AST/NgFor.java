package AST;

import java.util.List;

public class NgFor extends ASTNode{
    private String multi;
    private String ngFor;
    private String equal;
    private String let;
    private List<String> ids;
    private String of;

    public String getLet() {
        return let;
    }

    public void setLet(String let) {
        this.let = let;
    }

    public List<String> getIds() {
        return ids;
    }

    public void setIds(List<String> ids) {
        this.ids = ids;
    }

    public String getOf() {
        return of;
    }

    public void setOf(String of) {
        this.of = of;
    }

    public NgFor() {
        super("ngFor");
    }

    public String getMulti() {
        return multi;
    }

    public void setMulti(String multi) {
        this.multi = multi;
    }

    public String getNgFor() {
        return ngFor;
    }

    public void setNgFor(String ngFor) {
        this.ngFor = ngFor;
    }

    public String getEqual() {
        return equal;
    }

    public void setEqual(String equal) {
        this.equal = equal;
    }



    @Override
    public String toString() {
        return "NgFor { " +
                "multi='" + multi + "', " +
                "ngFor='" + ngFor + "', " +
                "equal='" + equal + "', " +

                "}";
    }
}
