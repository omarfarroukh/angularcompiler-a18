package AST;

import Antlr.BaseVisitor;

import java.util.List;

public class cssKey extends ASTNode{
    public List<String> ids;
    public List<Name> names;

    public List<Name> getNames() {
        return names;
    }

    public void setNames(List<Name> names) {
        this.names = names;
    }

    public cssKey() {
        super("css key");
    }

    public List<String> getIds() {
        return ids;
    }

    public void setIds(List<String> ids) {
        this.ids = ids;
    }

    @Override
    public String toString() {
     StringBuilder stringBuilder = new StringBuilder("css key: {");
        if (ids != null && !ids.isEmpty()) {
            stringBuilder.append("ids [");
            for (int i = 0; i < ids.size(); i++) {
                stringBuilder.append(ids.get(i));
                if (i < ids.size() - 1) {
                    stringBuilder.append(",");
                }
            }
            stringBuilder.append("]");
        }
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

}
