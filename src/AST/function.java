package AST;

import java.util.List;

public class function extends ASTNode {
    public String name,open_paren,close_paren,open_brace,close_brace;
    public List<functionParam>functionParams;
    public vv vv;
    public functionBody functionBody;
    public returnStatement returnStatement;

    public String getOpen_paren() {
        return open_paren;
    }

    public void setOpen_paren(String open_paren) {
        this.open_paren = open_paren;
    }

    public String getOpen_brace() {
        return open_brace;
    }

    public void setOpen_brace(String open_brace) {
        this.open_brace = open_brace;
    }

    public String getClose_paren() {
        return close_paren;
    }

    public void setClose_paren(String close_paren) {
        this.close_paren = close_paren;
    }

    public String getClose_brace() {
        return close_brace;
    }

    public void setClose_brace(String close_brace) {
        this.close_brace = close_brace;
    }

    public function() {
        super("function");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<functionParam> getFunctionParams() {
        return functionParams;
    }

    public void setFunctionParams(List<functionParam> functionParams) {
        this.functionParams = functionParams;
    }


    public AST.vv getVv() {
        return vv;
    }

    public void setVv(AST.vv vv) {
        this.vv = vv;
    }


    public AST.functionBody getFunctionBody() {
        return functionBody;
    }

    public void setFunctionBody(AST.functionBody functionBody) {
        this.functionBody = functionBody;
    }

    public AST.returnStatement getReturnStatement() {
        return returnStatement;
    }

    public void setReturnStatement(AST.returnStatement returnStatement) {
        this.returnStatement = returnStatement;
    }

    @Override
    public String toString() {
      StringBuilder stringBuilder = new StringBuilder("function :{");
     if (name != null) {
         stringBuilder.append("name" + name);
     }
        stringBuilder.append("vv").append(vv);

        if (functionParams != null && !functionParams.isEmpty()) {
            stringBuilder.append(" function parameters [");
            for (int i = 0; i <
                 functionParams.size(); i++) {
                stringBuilder.append(
                        functionParams.get(i));
                if (i <
                functionParams.size() - 1) {
                    stringBuilder.append(",");
                }
            }
            stringBuilder.append("]");
        }
        stringBuilder.append("function body ").append(functionBody);
        if (returnStatement != null) {
            stringBuilder.append("return statement").append(returnStatement);
        }
        stringBuilder.append("}");
       return  stringBuilder.toString();
    }


}
