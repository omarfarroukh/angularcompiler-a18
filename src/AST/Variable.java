package AST;

import Antlr.BaseVisitor;

import java.io.StringReader;
import java.util.List;

public class Variable extends ASTNode {

    public String name;
    public String modifier;
    public String visibility;
    public String id,semi_colon,equal;
    public VariableValue value;

    public String getEqual() {
        return equal;
    }

    public void setEqual(String equal) {
        this.equal = equal;
    }

    public String getSemi_colon() {
        return semi_colon;
    }

    public void setSemi_colon(String semi_colon) {
        this.semi_colon = semi_colon;
    }

    public Variable() {
        super("variable");
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModifier() {
        return modifier;
    }

    public void setModifier(String modifier) {
        this.modifier = modifier;
    }

    public String getVisibility() {
        return visibility;
    }

    public void setVisibility(String visibility) {
        this.visibility = visibility;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public VariableValue getValue() {
        return value;
    }

    public void setValue(VariableValue value) {
        this.value = value;
    }


    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("Variable {");

        if (visibility != null) {
            stringBuilder.append(" visibility='").append(visibility).append("',");
        }
        if (modifier != null) {
            stringBuilder.append(" modifier='").append(modifier).append("',");
        }
        if (name != null) {
            stringBuilder.append(name).append(",");
        }
        if (id != null) {
            stringBuilder.append(" vvs='").append(id).append("',");
        }

        if (value != null) {
            stringBuilder.append(" value='").append(value).append("'");
        }

        // إزالة الفاصلة الزائدة إذا كانت موجودة في النهاية
        if (stringBuilder.charAt(stringBuilder.length() - 1) == ',') {
            stringBuilder.deleteCharAt(stringBuilder.length() - 1);
        }

        stringBuilder.append(" }");

        return stringBuilder.toString();
    }




}
