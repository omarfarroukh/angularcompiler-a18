package AST;

import java.util.List;

public class ArrowFunction extends ASTNode{
    private List<String > ids;
    private String arrow,operator;
    private thisCall thisCall;

    public List<String> getIds() {
        return ids;
    }

    public void setIds(List<String> ids) {
        this.ids = ids;
    }

    public String getArrow() {
        return arrow;
    }

    public void setArrow(String arrow) {
        this.arrow = arrow;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public thisCall getThisCall() {
        return thisCall;
    }

    public void setThisCall(thisCall thisCall) {
        this.thisCall = thisCall;
    }

    public ArrowFunction(){super("arrow_function");}



}
