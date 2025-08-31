package AST;

public class Alt extends ASTNode{
   private String open_seq,close_seq,alt,equal,singlestring;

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

    public String getAlt() {
        return alt;
    }

    public void setAlt(String alt) {
        this.alt = alt;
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

    public Alt() {
        super("alt");
    }



}
