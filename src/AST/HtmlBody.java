package AST;


public class HtmlBody extends ASTNode {
    private html html1;

    public html getHtml1() {
        return html1;
    }

    public void setHtml1(html html1) {
        this.html1 = html1;
    }


    public HtmlBody() {
        super("html class");
    }

}
