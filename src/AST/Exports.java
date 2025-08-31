package AST;

import Antlr.BaseVisitor;

import java.util.List;

public class Exports extends ASTNode {
    private String export,class1,open_brac,close_brac,implement;
    public List<decorater> decorators;

    public List<String> ids;
    public classBody classBody;

    public String getImplement() {
        return implement;
    }

    public void setImplement(String implement) {
        this.implement = implement;
    }

    public String getExport() {
        return export;
    }

    public void setExport(String export) {
        this.export = export;
    }

    public String getClass1() {
        return class1;
    }

    public void setClass1(String class1) {
        this.class1 = class1;
    }

    public String getClose_brac() {
        return close_brac;
    }

    public void setClose_brac(String close_brac) {
        this.close_brac = close_brac;
    }

    public String getOpen_brac() {
        return open_brac;
    }

    public void setOpen_brac(String open_brac) {
        this.open_brac = open_brac;
    }

    public Exports() {
        super("export");
    }

    public List<decorater> getDecorators() {
        return decorators;
    }

    public void setDecorators(List<decorater> decorators) {
        this.decorators = decorators;
    }

    public AST.classBody getClassBody() {
        return classBody;
    }

    public void setClassBody(AST.classBody classBody) {
        this.classBody = classBody;
    }

    public List<String> getIds() {
        return ids;
    }

    public void setIds(List<String> ids) {
        this.ids = ids;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("Export :{");
        if (decorators != null && !decorators.isEmpty()) {
            stringBuilder.append("decorator :[");
            for (int i= 0;i < decorators.size();i++ ) {
                stringBuilder.append(decorators.get(i));
                if (i < decorators.size()-1) {
                    stringBuilder.append(",");
                }

            }
            stringBuilder.append("]");
        }
        if (ids != null && !ids.isEmpty()) {
            stringBuilder.append("class name and Parents classes :[");
            for (int i= 0;i < ids.size();i++ ) {
                stringBuilder.append(ids.get(i));
                if (i < ids.size()-1) {
                    stringBuilder.append("]");
                }
                stringBuilder.append("}");
            }
        }
        stringBuilder.append("class Body").append(classBody);
        stringBuilder.append("}");
        return stringBuilder.toString();

    }


}
