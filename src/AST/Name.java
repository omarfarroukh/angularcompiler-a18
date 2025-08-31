package AST;

public class Name extends ASTNode {
    public String id;


    public Name() {
        super("name");
    }

    public String getId() {
        return id;

    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "\nsy{" +
                "\nid='" + id + '\'' +
                '}';
    }
}
