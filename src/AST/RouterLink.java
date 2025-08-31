package AST;

public class RouterLink extends ASTNode{
    private String open_seq,close_seq,router_link,equal,singlestring;

    public String getOpen_seq() {
        return open_seq;
    }

    public void setOpen_seq(String open_seq) {
        this.open_seq = open_seq;
    }

    public String getClose_seq() {
        return close_seq;
    }

    public void setClose_seq(String close_seq) {
        this.close_seq = close_seq;
    }

    public String getRouter_link() {
        return router_link;
    }

    public void setRouter_link(String router_link) {
        this.router_link = router_link;
    }

    public String getEqual() {
        return equal;
    }

    public void setEqual(String equal) {
        this.equal = equal;
    }

    public String getSinglestring() {
        return singlestring;
    }

    public void setSinglestring(String singlestring) {
        this.singlestring = singlestring;
    }

    public RouterLink(){
        super("router_link");
    }
}
