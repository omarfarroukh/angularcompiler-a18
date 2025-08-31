package AST;

import Antlr.BaseVisitor;

import java.util.List;

public class constructor extends ASTNode {
    private List<functionParam> functionParams;
    private List<String>access_modes;
    private String constructor,open_brack,close_brack,open_cur,close_cur;

    public List<functionParam> getFunctionParams() {
        return functionParams;
    }

    public void setFunctionParams(List<functionParam> functionParams) {
        this.functionParams = functionParams;
    }

    public void setAccess_modes(List<String> access_modes) {
        this.access_modes = access_modes;
    }

    public String getOpen_cur() {
        return open_cur;
    }

    public void setOpen_cur(String open_cur) {
        this.open_cur = open_cur;
    }

    public String getClose_cur() {
        return close_cur;
    }

    public void setClose_cur(String close_cur) {
        this.close_cur = close_cur;
    }

    public List<String> getAccess_modes() {
        return access_modes;
    }

    public String getOpen_brack() {
        return open_brack;
    }

    public void setOpen_brack(String open_brack) {
        this.open_brack = open_brack;
    }

    public String getClose_brack() {
        return close_brack;
    }

    public void setClose_brack(String close_brack) {
        this.close_brack = close_brack;
    }

    public String getConstructor() {
        return constructor;
    }

    public void setConstructor(String constructor) {
        this.constructor = constructor;
    }

    public functionBody functionBody;

    public constructor() {
        super("constructor");
    }

    public AST.functionBody getFunctionBody() {
        return functionBody;
    }

    public void setFunctionBody(AST.functionBody functionBody) {
        this.functionBody = functionBody;
    }




    @Override
    public String toString() {
      StringBuilder stringBuilder = new StringBuilder("constructor : {");
      stringBuilder.append("function body : "+ functionBody);

        stringBuilder.append("}");
        return stringBuilder.toString();
    }


}
