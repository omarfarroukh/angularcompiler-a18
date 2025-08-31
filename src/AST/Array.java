package AST;

import java.util.List;
public class Array extends ASTNode {
    public List<SubValue> subValues;
    public String open_sq,close_sq;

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

    public Array() {
        super("array");
    }
    public List<SubValue> getSubValues() {
        return subValues;
    }
    public void setSubValues(List<SubValue> subValues) {
        this.subValues = subValues;
    }
    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("Array :{");
        if (subValues != null && !subValues.isEmpty()) {
            stringBuilder.append("subValue[");
            for (int i = 0; i < subValues.size(); i++) {
                stringBuilder.append(subValues.get(i));
                if (i < subValues.size() - 1) {
                    stringBuilder.append(",");
                }
            }
            stringBuilder.append("]");
        }
        stringBuilder.append("}");
        return stringBuilder.toString();
    }


}
