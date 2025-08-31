package AST;

import java.util.List;

public class FunctionCall extends ASTNode{
    private List<String> ids;
    private String open_br,close_br,semi_colon;
    private ArrowFunction arrowFunction;



public FunctionCall(){
super("function_call");
}


    public List<String> getIds() {
        return ids;
    }

    public void setIds(List<String> ids) {
        this.ids = ids;
    }

    public String getOpen_br() {
        return open_br;
    }

    public void setOpen_br(String open_br) {
        this.open_br = open_br;
    }

    public String getClose_br() {
        return close_br;
    }

    public void setClose_br(String close_br) {
        this.close_br = close_br;
    }

    public String getSemi_colon() {
        return semi_colon;
    }

    public void setSemi_colon(String semi_colon) {
        this.semi_colon = semi_colon;
    }

    public ArrowFunction getArrowFunction() {
        return arrowFunction;
    }

    public void setArrowFunction(ArrowFunction arrowFunction) {
        this.arrowFunction = arrowFunction;
    }
}
