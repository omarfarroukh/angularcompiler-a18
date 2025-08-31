package AST;

import Antlr.BaseVisitor;

import java.util.List;

public class dotdot extends ASTNode {
    public String id,open_paren,close_paren;
    public List<String> strings;
    public List<vv> vvs;

    public String getOpen_paren() {
        return open_paren;
    }

    public void setOpen_paren(String open_paren) {
        this.open_paren = open_paren;
    }

    public String getClose_paren() {
        return close_paren;
    }

    public void setClose_paren(String close_paren) {
        this.close_paren = close_paren;
    }

    public dotdot() {
        super("dot dot");
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getStrings() {
        return strings;
    }

    public void setStrings(List<String> strings) {
        this.strings = strings;
    }

    public List<vv> getVvs() {
        return vvs;
    }

    public void setVvs(List<vv> vvs) {
        this.vvs = vvs;
    }




    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("Dot Dot : {");
        stringBuilder.append("id : " + id);

        if (vvs != null && !vvs.isEmpty()) {
            stringBuilder.append(" vvs [");
            for (int i = 0; i < vvs.size(); i++) {
                stringBuilder.append(vvs.get(i));
                if (i < vvs.size() - 1) {
                    stringBuilder.append(",");
                }
            }
            stringBuilder.append("]");
        }

        if (strings != null && !strings.isEmpty()) {
            stringBuilder.append(" strings [");
            for (int i = 0; i < strings.size(); i++) {
                stringBuilder.append(strings.get(i));
                if (i < strings.size() - 1) {
                    stringBuilder.append(",");
                }
            }
            stringBuilder.append("]");
        }
        stringBuilder.append("}");
        return stringBuilder.toString();

    }

}
