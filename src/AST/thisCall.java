package AST;

import Antlr.BaseVisitor;

import java.util.List;

public class thisCall  extends ASTNode{
    private String this1;
    private List<String> ids,dots;
    private VariableValue variableValues;
    private List<dotdot> dotdots;

    public List<String> getDots() {
        return dots;
    }

    public void setDots(List<String> dots) {
        this.dots = dots;
    }

    public String getThis1() {
        return this1;
    }

    public void setThis1(String this1) {
        this.this1 = this1;
    }

    public thisCall() {
        super("thisCall");
    }

    public List<String> getIds() {
        return ids;
    }

    public void setIds(List<String> ids) {
        this.ids = ids;
    }

    public VariableValue getVariableValues() {
        return variableValues;
    }

    public void setVariableValues(VariableValue variableValues) {
        this.variableValues = variableValues;
    }

    public List<dotdot> getDotdots() {
        return dotdots;
    }

    public void setDotdots(List<dotdot> dotdots) {
        this.dotdots = dotdots;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("thisCall {");

        if (ids != null && !ids.isEmpty()) {
            stringBuilder.append(" ids=[");
            for (int i = 0; i < ids.size(); i++) {
                stringBuilder.append(ids.get(i));
                if (i < ids.size() - 1) {
                    stringBuilder.append(", ");
                }
            }
            stringBuilder.append("], ");
        }

        if (variableValues != null) {
            stringBuilder.append(" variableValues=").append(variableValues).append(", ");
        }

        if (dotdots != null && !dotdots.isEmpty()) {
            stringBuilder.append(" dotdots=[");
            for (int i = 0; i < dotdots.size(); i++) {
                stringBuilder.append(dotdots.get(i));
                if (i < dotdots.size() - 1) {
                    stringBuilder.append(", ");
                }
            }
            stringBuilder.append("]");
        }

        // إزالة الفاصلة الزائدة إن وجدت
        if (stringBuilder.charAt(stringBuilder.length() - 2) == ',') {
            stringBuilder.deleteCharAt(stringBuilder.length() - 2);
        }

        stringBuilder.append(" }");

        return stringBuilder.toString();
    }





}

