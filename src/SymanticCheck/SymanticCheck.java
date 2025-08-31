package SymanticCheck;

import AST.SymbolTable;
import AST.Row;
import org.stringtemplate.v4.ST;

import java.util.*;

public class SymanticCheck {
    private  List<Error> errors ;
    public  SymbolTable symbolTable;

    public  SymanticCheck(){
        errors = new ArrayList<>();
    }
    public List<Error> getErrors() {
        return errors;
    }

    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    public void setSymbolTable(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

    public void setErrors(List<Error> errors) {
        this.errors = errors;
    }


//    public SymanticCheck(SymbolTable symbolTable) {
//        this.symbolTable = symbolTable;
//        collectClassDeclarations();
//    }
//
//    private void collectClassDeclarations() {
//        for (Row row : symbolTable.getAllRows()) {
//            if ("class".equalsIgnoreCase(row.getType())) {
//                classDeclarations
//                        .computeIfAbsent(row.getName(), k -> new ArrayList<>())
//                        .add(row);
//            }
//        }
//    }

//    public void checkForDuplicateClasses() {
//        for (Map.Entry<String, List<Row>> entry : classDeclarations.entrySet()) {
//            if (entry.getValue().size() > 1) {
//                Row first = entry.getValue().get(0);
//                for (int i = 1; i < entry.getValue().size(); i++) {
//                    Row duplicate = entry.getValue().get(i);
//                    errors.add(String.format(
//                            "Duplicate class '%s' found (first declared in scope level %d, duplicate in scope level %d)",
//                            entry.getKey(),
//                            first.getScope_level(),
//                            duplicate.getScope_level()
//                    ));
//                }
//            }
//        }
//    }


    public boolean hasErrors() {
        return !errors.isEmpty();
    }



    public boolean InitFunctionCheck(){
        boolean IsError=false;
        for (Row row : symbolTable.getPrintMap().values()) {
           if(Objects.equals(row.getType(), "Import") &&
               row.getValue().contains("identifiers: [OnInit]")
           && symbolTable.IsExist("constructor")) {
               Row constructor = symbolTable.lookAt("constructor");

               if(constructor.getValue().contains("function_name: ngOnInit")){
//                   System.out.println("error ng init cannot be at constructor !!!");
                   IsError = true;
                   break;
               }
           }
        }
        return IsError;
    }




    public boolean NgInterfaceImportCheck(){

        boolean IsError=false;
        for (Row row : symbolTable.getPrintMap().values()) {
           if((Objects.equals(row.getType(), "Import"))){

               if((!row.getValue().contains("identifiers: [CommonModule]")
                       && symbolTable.IsExist("ngFor"))
                       ||
                       (row.getValue().contains("identifiers: [CommonModule]")&&
                               !symbolTable.IsExist("Imports")
                               && symbolTable.IsExist("ngFor"))
               ){
                   IsError = true;
               }
               else
               {
                   IsError = false;
                   break;
               }
            }
           else break;
        }
        return IsError;
    }


    public boolean DuplicateClassDefCheck(){
        boolean IsError=false;
        List<String> classList = new ArrayList<>();
        for (Row row : symbolTable.getPrintMap().values()) {
            if(row.getName().contains("class_id")) {
                for (int i = 0; i < classList.size(); i++) {
                    if(Objects.equals(classList.get(i), row.getValue())){
                        IsError = true;
                        break;
                    }
                }
                classList.add(row.getValue());
            }
        }
        return IsError;
    }

    public boolean VariableMatchCheck(){

        boolean IsError=false;
        for (Row row : symbolTable.getPrintMap().values()) {
            if(Objects.equals(row.getName(), "ngFor_variable_list")) {
                Row classbody_variables = symbolTable.lookAtByName("classBody_variables");
                if (classbody_variables.getValue().contains(row.getValue()))
                {
                    break;
                }
                else {
                    IsError = true;
                    break;
                }
            }
    }
//        if(IsError)
//            System.out.println("error variable does not match in class and ngfor !!!");
return IsError;
}


public boolean VariableDefHtmlMatchCheck(){

    boolean IsError=false;
    String ngFor_variable_singular = "";
    List<Row> this_call_variables = new ArrayList<>();
    if(!symbolTable.IsExist("ngFor"))
        return false;
    for (Row row : symbolTable.getPrintMap().values()) {
        if((Objects.equals(row.getName(), "ngFor_variable_singular"))){
        ngFor_variable_singular = row.getValue();
        }
        if((Objects.equals(row.getType(), "thisCall"))){
            this_call_variables.add(row);
        }
    }

    for (int i = 0; i < this_call_variables.size(); i++) {
        if(!Objects.equals(ngFor_variable_singular, this_call_variables.get(i).getValue())){
            IsError = true;
            break;
        }
    }
//    if(IsError)
//        System.out.println("error ngfor variable does not match in html element !!! ");
    return IsError;

}


public void PrintErrors(){
    for (int i = 0; i < errors.size(); i++) {
        System.out.println(errors.get(i).getDescription());
        System.out.println();
        errors.get(i).getSymbolTable().print();
    }

}

}