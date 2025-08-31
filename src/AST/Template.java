package AST;

public class Template extends  ASTNode {
    private String templete,colon;
    private HtmlBody htmlBody;

    public HtmlBody getHtmlBody() {
        return htmlBody;
    }

    public void setHtmlBody(HtmlBody htmlBody) {
        this.htmlBody = htmlBody;
    }

    public String getTemplete() {
        return templete;
    }

    public void setTemplete(String templete) {
        this.templete = templete;
    }

    public String getColon() {
        return colon;
    }

    public void setColon(String colon) {
        this.colon = colon;
    }

    public Template() {
        super("Template");

    }


    @Override
    public String toString() {
        return "Template{"
                + htmlBody + '\'' +
                '}';
    }
}
