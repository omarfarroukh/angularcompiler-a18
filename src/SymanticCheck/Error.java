package SymanticCheck;

import AST.SymbolTable;
import org.stringtemplate.v4.ST;

public class Error {
  public String description;
    public   SymbolTable symbolTable;


public Error(){
     symbolTable = new SymbolTable();
}
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    public void setSymbolTable(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

}
