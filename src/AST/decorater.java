package AST;

import java.security.PrivateKey;

public class decorater extends ASTNode {


    private ComponentConfig componentConfig;
    private String at,open_brac,close_brac;
    private String component;
    public decorater() {
        super("decorater");
    }

    public String getOpen_brac() {
        return open_brac;
    }

    public void setOpen_brac(String open_brac) {
        this.open_brac = open_brac;
    }

    public String getClose_brac() {
        return close_brac;
    }

    public void setClose_brac(String close_brac) {
        this.close_brac = close_brac;
    }

    public ComponentConfig getComponentConfig() {
        return componentConfig;
    }

    public String getAt() {
        return at;
    }

    public void setAt(String at) {
        this.at = at;
    }

    public String getComponent() {
        return component;
    }

    public void setComponent(String component) {
        this.component = component;
    }

    public void setComponentConfig(ComponentConfig componentConfig) {
        this.componentConfig = componentConfig;
    }


    @Override
    public String toString() {
        return "\ndecorator{" +
                "\n component config =" + componentConfig +
                "\n }";
    }
}
