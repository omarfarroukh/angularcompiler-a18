package Antlr;

import AST.*;
import AST.Map;
import SymanticCheck.SymanticCheck;
import SymanticCheck.Error;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;


import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;
public class BaseVisitor extends AngParserBaseVisitor<ASTNode> {

    public BaseVisitor() {

    }

    SymbolTable symbolTable = new SymbolTable();
    SymanticCheck symanticCheck=new SymanticCheck();
//    private Deque<String> scopeStack = new ArrayDeque<>();

//     private String {
//         return scopeStack.isEmpty() ? "global" :scopeStack.peek();
//     }
//    private String getEnclosingscope() {
//        Iterator<String> it = scopeStack.iterator();
//        it.next();
//        return it.hasNext() ? it.next() : "global";
//    }


    @Override
    public ASTNode visitComponentConfig(AngParser.ComponentConfigContext ctx) {

        String componentscope = "Component: " ;
//        scopeStack.push(componentscope);
        Selector selector = (Selector) visit(ctx.selector());

        TemplateUrl templateUrl = ctx.templateUrl() != null ? (TemplateUrl) visit(ctx.templateUrl()) : null;
        Template template = ctx.template() != null ? (Template) visit(ctx.template()) : null;

        StyleUrls styleUrls = ctx.styleUrls() != null ? (StyleUrls) visit(ctx.styleUrls()) : null;
        Imports imports =ctx.imports() != null ? (Imports) visit(ctx.imports()) : null;

        ComponentConfig componentConfig = new ComponentConfig();
        componentConfig.setSelector(selector);
        componentConfig.setTemplateUrl(templateUrl);
        componentConfig.setTemplate(template);
        componentConfig.setStyleUrls(styleUrls);
        componentConfig.setImports(imports);


        String value = "";
        if (templateUrl != null) value+= "templateUrl: " + templateUrl.getValue();
        if (template != null) value+= "template: " + template.getHtmlBody();
        if (styleUrls != null) value += "styleUrls: " + styleUrls.getValues();
        symbolTable.add(
                "Component",
                "ComponentConfig",
                value

        );

        symbolTable.add("Html",
                "Template",
                template.toString(),
                "NgError");



        return componentConfig;
    }

    @Override
    public ASTNode visitHtml_body(AngParser.Html_bodyContext ctx){
        HtmlBody htmlBody =new HtmlBody();
        htmlBody.setHtml1((html) visit(ctx.html()));
        return htmlBody;
    }



    @Override
    public ASTNode visitTemplate(AngParser.TemplateContext ctx) {
        Template template = new Template();
        template.setColon(ctx.COLON().getText());
        template.setTemplete(ctx.TEMPLATE().getText());
        HtmlBody The_template= (HtmlBody) visit(ctx.html_body());
            template.setHtmlBody(The_template);


            symbolTable.add(
                    "template",
                    "Template",
                   The_template.toString()

            );
//        }

        return template;
    }


    @Override
    public ASTNode visitStyleUrls(AngParser.StyleUrlsContext ctx) {

      StyleUrls styleUrls = new StyleUrls();
      styleUrls.setStyle(ctx.STYLES().getText() ==null ? ctx.STYLE().getText() : ctx.STYLES().getText());
      styleUrls.setColon(ctx.COLON().getText());
      Array array = (Array) visit(ctx.array());
      styleUrls.setArray(array);

      List<String> values = new ArrayList<>();
      for (SubValue subValue : array.getSubValues()){
          values.add(subValue.toString());
      }
      styleUrls.setValues(values);
      symbolTable.add(
              "Styleurls",
              "Styleurls",
              String.join(",",values)
//              
      );
      return styleUrls;
    }

    @Override
    public ASTNode visitTemplateUrl(AngParser.TemplateUrlContext ctx) {
       TemplateUrl templateUrl = new TemplateUrl();
       if (ctx != null && ctx.SingleLineString() != null) {
           String raw = ctx.SingleLineString().getText();
           String value = raw.substring(1, raw.length() - 1);
           templateUrl.setValue(value);

           symbolTable.add(
                   "templateUrl",
                   "templateUrl",
                          value
//                         
           );
       }
       return templateUrl;
    }

    @Override
    public ASTNode visitSelector(AngParser.SelectorContext ctx) {
        Selector selector = new Selector();
        if (ctx != null &&ctx.SingleLineString() != null) {
            String raw = ctx.SingleLineString().getText();
            String value = raw.substring(1, raw.length() - 1);
            selector.setValue(value);
            selector.setSelector(ctx.SELECTOR().getText());
            selector.setColon(ctx.COLON().getText());
//            String currentscope = ;
            symbolTable.add(
                    "selector",
                    "selector",
                    value
//                   currentscope
            );
        }
        return selector;
    }

    //---------App----start Node
    @Override
    public App visitApp(AngParser.AppContext ctx) {
      App app = new App();
      Row row = new Row();

      List<ImportR>  importRS=  new ArrayList<>();
      List<function> functions = new ArrayList<>();
      List<Variable> variables = new ArrayList<>();
      List<Exports> exports = new ArrayList<>();
      List<interfaceCode> interfaceCodes = new ArrayList<>();
     for (int i =0 ; i<ctx.importR().size();i++) {
         ImportR importR = (ImportR) visit(ctx.importR().get(i));

         importRS.add(importR);
     }

     for (int i =0 ; i<ctx.function().size();i++) {
         functions.add((function) visit(ctx.function().get(i)));
     }
     for (int i =0 ; i<ctx.variable().size();i++) {
         variables.add((Variable) visit(ctx.variable().get(i)));

     }
     for (int i =0 ; i<ctx.exports().size();i++) {
         exports.add((Exports)visit(ctx.exports().get(i)));

     }
     for (int i =0 ; i<ctx.interfaceCode().size();i++) {
         interfaceCodes.add((interfaceCode) visit(ctx.interfaceCode().get(i)));
     }
     app.setImportRS(importRS);
     app.setExports(exports);
    symanticCheck.setSymbolTable(symbolTable);
     if(symanticCheck.InitFunctionCheck())
     {
         StringBuilder stringBuilder=new StringBuilder();

         Error error = new Error();
         for (Row row1 : symbolTable.getPrintMap().values()) {

           if(stringBuilder.append(row1.getRelatedError()).toString().contains("InitFunctionError")){
               error.getSymbolTable().add(
                       row1.getName(),
                       row1.getType(),
                       row1.getValue(),
                       row1.getRelatedError()
               );
               stringBuilder.setLength(0);
           }
         }
         error.setDescription("error ng init cannot be at constructor !!!");
            symanticCheck.getErrors().add(error);
//         symanticCheck.getErrors().get(0).getSymbolTable().print();
     }


     if(symanticCheck.NgInterfaceImportCheck())
        {
            StringBuilder stringBuilder=new StringBuilder();

            Error error = new Error();
            for (Row row1 : symbolTable.getPrintMap().values()) {

                if(stringBuilder.append(row1.getRelatedError()).toString().contains("NgInterfaceImportError")){
                    error.getSymbolTable().add(
                            row1.getName(),
                            row1.getType(),
                            row1.getValue(),
                            row1.getRelatedError()
                    );
                    stringBuilder.setLength(0);
                }
            }
            error.setDescription("error cant use ngfor if you dont import CommonModule !!!");
            symanticCheck.getErrors().add(error);
//         symanticCheck.getErrors().get(0).getSymbolTable().print();
        }

     if(symanticCheck.DuplicateClassDefCheck()){
         StringBuilder stringBuilder=new StringBuilder();

         Error error = new Error();
         for (Row row1 : symbolTable.getPrintMap().values()) {

             if(stringBuilder.append(row1.getRelatedError()).toString().contains("DuplicateClassError")){
                 error.getSymbolTable().add(
                         row1.getName(),
                         row1.getType(),
                         row1.getValue(),
                         row1.getRelatedError()
                 );
                 stringBuilder.setLength(0);
             }
         }
         error.setDescription("error duplicate class definetion !!!");
         symanticCheck.getErrors().add(error);
//         symanticCheck.getErrors().get(0).getSymbolTable().print();
     }



      if(symanticCheck.VariableMatchCheck()){
    StringBuilder stringBuilder=new StringBuilder();

         Error error = new Error();
         for (Row row1 : symbolTable.getPrintMap().values()) {

           if(stringBuilder.append(row1.getRelatedError()).toString().contains("VariableMatchError")){
               error.getSymbolTable().add(
                       row1.getName(),
                       row1.getType(),
                       row1.getValue(),
                       row1.getRelatedError()
               );
               stringBuilder.setLength(0);
           }
         }
    error.setDescription("error variable does not match in class and ngfor !!!");

    symanticCheck.getErrors().add(error);
//         symanticCheck.getErrors().get(0).getSymbolTable().print();
}

      if(symanticCheck.VariableDefHtmlMatchCheck()){
            StringBuilder stringBuilder=new StringBuilder();

            Error error = new Error();
            for (Row row1 : symbolTable.getPrintMap().values()) {

                if(stringBuilder.append(row1.getRelatedError()).toString().contains("VariableDefHtmlMatchError")){
                    error.getSymbolTable().add(
                            row1.getName(),
                            row1.getType(),
                            row1.getValue(),
                            row1.getRelatedError()
                    );
                    stringBuilder.setLength(0);
                }
            }
            error.setDescription("error ngfor variable does not match in html element !!!");
            symanticCheck.getErrors().add(error);
//         symanticCheck.getErrors().get(0).getSymbolTable().print();
        }





        symanticCheck.PrintErrors();
        symbolTable.print();
      return app;
    }


    @Override
    public ASTNode visitImports(AngParser.ImportsContext ctx) {
        Imports imports= new Imports();
        imports.setOpen_sq(ctx.OPEN_SQUARE().getText());
        imports.setClose_sq(ctx.CLOSE_SQUARE().getText());
        imports.setColon(ctx.COLON().getText());
        imports.setImports(ctx.IMPORTS().getText());
        List<String> Ids = new ArrayList<>();
        if(ctx.ID() !=null){
            for (int i = 0; i <ctx.ID().size() ; i++) {
                Ids.add(ctx.ID(i).getText());

            }
            imports.setIds(Ids);
        }
        symbolTable.add("imports",
                "Imports",
                imports.toString(),
                "NgInterfaceImportError"
                );

        return imports;
    }

    @Override
    public ASTNode visitImportR(AngParser.ImportRContext ctx) {
     ImportR imp = new ImportR();
     imp.setFrom(ctx.FROM().getText());
     if (ctx.SIGNAL() != null) {
         imp.setSignal(ctx.SIGNAL().getText());
     }
     if(ctx.COMPONENT() !=null){
         imp.setComponent(ctx.COMPONENT().getText());
     }
     imp.setSls(ctx.SingleLineString().getText());
        if (ctx.ID() != null && !ctx.ID().isEmpty()) {
                    List<String> strings = ctx.ID().stream()
                    .map(ParseTree::getText).collect(toList());
         imp.setIdentifiers(strings);
        }
        Row row = new Row();
        row.setType("Import");
        StringBuilder value = new StringBuilder("from: " + imp.getFrom());
        if (imp.getSignal() != null) {
            value.append(", signal: ").append(imp.getSignal());
        }
        if (imp.getIdentifiers() != null && !imp.getIdentifiers().isEmpty()) {
            value.append(", identifiers: ").append(imp.getIdentifiers());
        }


        symbolTable.add(
                "import_" + ThreadLocalRandom.current().nextInt(1,100),
                "Import",
                value.toString());

    StringBuilder error_string = new StringBuilder();

        symbolTable.add(
                "import_identifiers_" + ThreadLocalRandom.current().nextInt(1,100),
                "Import",
                value.toString().contains("identifiers: [OnInit]") ? "[OnInit]" : value.toString(),
                error_string.append("InitFunctionError").append("NgInterfaceImportError").toString()
        );


        return imp;
    }

    //----------Here in Symbol Table-----------
    @Override
    public ASTNode visitExports(AngParser.ExportsContext ctx) {

        Exports exports = new Exports();
        exports.setExport(ctx.EXPORT().getText());;
        exports.setClass1(ctx.CLASS().getText());
        exports.setOpen_brac(ctx.OPEN_BRACE().getText());
        exports.setClose_brac(ctx.CLOSE_BRACE().getText());
        if(ctx.IMPLEMENT()!=null)
            exports.setImplement(ctx.IMPLEMENT().getText());
//        String className = ctx.ID(0).getText();
        List<decorater> decoraters = new ArrayList<>();
        for (AngParser.DecoraterContext decoraterContext : ctx.decorater()) {
            if (decoraterContext != null) {
                decoraters.add((decorater) visit(decoraterContext));
            }
        }
        exports.setDecorators(decoraters);
//        symbolTable.enterScope();
        List<String> ids = new ArrayList<>();
        if (ctx.ID() != null && !ctx.ID().isEmpty()) {
            ids = ctx.ID().stream()
                    .map(ParseTree::getText).collect(toList());
                     exports.setIds(ids);
        }
//        classBody classBody = null;
        if (ctx.classBody() != null) {
//            scopeStack.push(className);
            exports.setClassBody((classBody) visit(ctx.classBody()));
//            exports.setClassBody(classBody);

//            scopeStack.pop();
        }

        StringBuilder value = new StringBuilder();
        if (!ids.isEmpty()) {
            value.append("class name: ").append(ids.get(0));
            for(int i=0 ; i<ids.size() ; i++){
                value.append(" Id" + i + ": ").append(ids.get(i)).append(", ") ;
            }
        }


        if (!decoraters.isEmpty()) {
            if (!value.isEmpty()) value.append(", ");
            value.append("decorators: ").append(decoraters);
        }

        if (ctx.classBody() != null) {
            if (!value.isEmpty()) value.append(", ");
            value.append("classBody: present");
        }


        String name = ids.isEmpty() ? "UnnamedClass" : ids.get(0);
        StringBuilder export_statment = new StringBuilder();
        StringBuilder error_string = new StringBuilder();

        export_statment.append(ctx.EXPORT().getText()).append(" " + ctx.CLASS().getText());
        for (int i = 0; i < ctx.ID().size(); i++) {

            export_statment.append(" " + ctx.ID(i).getText());
            symbolTable.add(!Objects.equals(ctx.ID(i).getText(), "OnInit") ? "class_id_"+ ThreadLocalRandom.current().nextInt(1,100) : "interface_name",
                    "export",
                    ctx.ID(i).getText(),
                    error_string.append("InitFunctionError").append("DuplicateClassError").toString()
            );
            error_string.setLength(0);

        }
        if(ctx.IMPLEMENT() != null){
            export_statment.append(" " + ctx.IMPLEMENT().getText());
            symbolTable.add("implement",
                    "export",
                    ctx.IMPLEMENT().getText(),
                    error_string.append("InitFunctionError").toString()
            );
        }



        symbolTable.add(name, "export", value.toString());
        symbolTable.add("export_class_statment_" + ThreadLocalRandom.current().nextInt(1,100),
                "export",
                export_statment.toString(),
                error_string.append("DuplicateClassError").toString()
        );
        return exports;
    }

    @Override
    public ASTNode visitClassBody(AngParser.ClassBodyContext ctx) {
        classBody body = new classBody();
symbolTable.enterScope();
        List<Variable> variables = new ArrayList<>();
//        for (AngParser.VariableContext variableContext : ctx.variable()) {
//            if (variableContext != null) {
//                variables.add((Variable) visit(variableContext));
//            }
//            for (int i = 0; i < variableContext.; i++) {
//
//            }
//        }
        StringBuilder varNames = new StringBuilder();

        if (ctx.variable() != null){
            for (int i = 0; i <ctx.variable().size() ; i++) {
                variables.add((Variable) visit(ctx.variable(i)));
            }
            for (int i = 0; i < variables.size(); i++) {
                varNames.append(variables.get(i) + " , ");
            }
        }
        body.setVariables(variables);

        List<function> functions = new ArrayList<>();
        if(ctx.function()!=null){
       for (int i =0; i <ctx.function().size();i++) {
           functions.add((function) visit(ctx.function().get(i)));
       }
       body.setFunctions(functions);
        }

        List<constructor> constructors = new ArrayList<>();
       if(ctx.constructor()!=null){
           for (int i=0;i<ctx.constructor().size();i++) {
               constructors.add((constructor) visit(ctx.constructor().get(i)));
           }
           body.setConstructors(constructors);
       }


        StringBuilder value = new StringBuilder();
        StringBuilder error_string =new StringBuilder();
        value.append("variables: ").append(variables.size()).append(", ");
        value.append("functions: ").append(functions.size()).append(", ");
        value.append("constructors: ").append(constructors.size());


      // String scope = ;
      symbolTable.add(
              "classBody",
              "structure",
              value.toString()

      );

      if(!varNames.toString().isEmpty()){
          symbolTable.add(
                  "classBody_variables",
                  "classbody",
                  varNames.toString(),
                  error_string.append("VariableMatchError").toString()

          );
      }


    symbolTable.exitScope();
        return body;

        }
    @Override
    public ASTNode visitDecorater(AngParser.DecoraterContext ctx) {

        decorater decoratorNode = new decorater();
        ComponentConfig componentConfig=new ComponentConfig();
        decoratorNode.setAt(ctx.AT().getText());
        decoratorNode.setComponent(ctx.COMPONENT().getText());
        decoratorNode.setOpen_brac(ctx.OPEN_PAREN().getText());
        decoratorNode.setClose_brac(ctx.CLOSE_PAREN().getText());


        if (ctx.componentConfig() != null) componentConfig = (ComponentConfig) visit(ctx.componentConfig());

        decoratorNode.setComponentConfig(componentConfig);


            String value = componentConfig !=null ? componentConfig.toString() :" no config";

            symbolTable.add(
                    "component_config",
                    "decorator",
                    value
            );

        return decoratorNode;
    }

    @Override
    public ASTNode visitMap(AngParser.MapContext ctx) {
     Map map = new Map();
     for (int i =0 ; i < ctx.children.size(); i+= 2) {
         String key = ctx.children.get(i).getText();
         if (i +1 < ctx.children.size()) {
             ASTNode value = visit(ctx.children.get(i + 1));
             map.addEntry(key, value);
         }else {
             throw new IllegalArgumentException("Invalid map structure: missing value for key" + key);

         }
     }
      // String scope = ;
     symbolTable.add(
             "map",
             "structure",
             map.toString()
     );

        return map;
    }

    @Override
    public ASTNode visitValue(AngParser.ValueContext ctx) {
        Value value = new Value();
        String valueType = "";
        String valueContent = "";
        if (ctx.subValue() != null) {
           SubValue subValue =(SubValue) visit(ctx.subValue());
           value.setSubValue(subValue);
            valueType ="subValue";
            valueContent = subValue.toString();
        }

        if (ctx.array() !=  null) {
            Array arr = (Array) visit(ctx.array());
            value.setArray(arr);
            valueType = "array";
            valueContent = arr.toString();
        }
        // String scope = ;
        symbolTable.add(
                "value",
                valueType,
                valueContent
        );

        return value;

    }

    @Override
    public ASTNode visitArray(AngParser.ArrayContext ctx) {
        Array array = new Array();
        array.setOpen_sq(ctx.OPEN_SQUARE().getText());
        array.setClose_sq(ctx.CLOSE_SQUARE().getText());
        List<SubValue> subValues = new ArrayList<>();

        for (AngParser.SubValueContext subValueContext :ctx.subValue()) {
            if (subValueContext != null) {
                subValues.add((SubValue) visit(subValueContext));
            }
        }
        array.setSubValues(subValues);


        StringBuilder value = new StringBuilder();
        value.append("subValues: [");
        for (int i = 0; i < subValues.size(); i++) {
            value.append(subValues.get(i).toString());
            if (i < subValues.size() - 1) {
                value.append(", ");
            }
        }
        value.append("]");

        symbolTable.add(
                "array",
                "array",
                value.toString()
                
        );

        return array;

    }

    @Override
    public ASTNode visitSubValue(AngParser.SubValueContext ctx) {
        SubValue subValue = new SubValue();

        if (ctx.SingleLineString() != null) {
            subValue.setString(ctx.SingleLineString().getText());
        }

        if (ctx.ID() != null) {
            subValue.setId(ctx.ID().getText());
        }

        if (ctx.DECIMEL() != null) {
            try {
                subValue.setDecimal(Integer.parseInt(ctx.DECIMEL().getText()));
            }catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid decimal value: " + ctx.DECIMEL().getText(), e);
            }
        }

        List<cssCode> cssCodes = new ArrayList<>();
        for (AngParser.CssCodeContext cssCodeContext : ctx.cssCode()) {
            if (cssCodeContext != null) {
                cssCodes.add((cssCode) visit(cssCodeContext));
            }
        }
        subValue.setCssCode(cssCodes);

        List<ObjectInArray> objectsInArray = new ArrayList<>();
        if(ctx.objectInArray()!=null){

        for (AngParser.ObjectInArrayContext objCtx : ctx.objectInArray()) {
            if (objCtx != null) {
                objectsInArray.add((ObjectInArray) visit(objCtx));
            }
        }
        subValue.setObjectInArray(objectsInArray);

        }

        StringBuilder value = new StringBuilder();
        if (subValue.getString() != null) value.append("string: ").append(subValue.getString());
        if (subValue.getId() != null) value.append(", id: ").append(subValue.getId());
        if (subValue.getDecimal() != null) value.append(", decimal: ").append(subValue.getDecimal());
        if (!cssCodes.isEmpty()) value.append(", cssCode: ").append(cssCodes.size()).append(" items");
        if (!objectsInArray.isEmpty()) value.append(", objectsInArray: ").append(objectsInArray.size()).append(" items");

        symbolTable.add(
                "subValue",
                "complex",
                value.toString()
        );

        return subValue;
//        // Build a string representation of the subValue
//        StringBuilder value = new StringBuilder();
//        if (subValue.getString() != null) {
//            value.append("string: ").append(subValue.getString());
//        }
//        if (subValue.getId() != null) {
//            if (value.length() > 0) value.append(", ");
//            value.append("id: ").append(subValue.getId());
//        }
//        if (subValue.getDecimal() != null) {
//            if (value.length() > 0) value.append(", ");
//            value.append("decimal: ").append(subValue.getDecimal());
//        }
//        if (!cssCodes.isEmpty()) {
//            if (value.length() > 0) value.append(", ");
//            value.append("cssCode: ").append(cssCodes);
//        }

//       symbolTable.add(
//               "subValue",
//               "value",
//               value.toString()
//
//       );
//        return subValue;

    }

    /////////////////////////////// new
    @Override
    public ASTNode visitObjectInArray(AngParser.ObjectInArrayContext ctx) {
        List<Property> properties = new ArrayList<>();

        for (AngParser.PropertyContext propCtx : ctx.property()) {
            properties.add((Property) visit(propCtx));
        }
        ObjectInArray objectInArray=new ObjectInArray("ObjectInArray", properties);
        objectInArray.setOpen_brace(ctx.OPEN_BRACE().getText());
        objectInArray.setClose_brace(ctx.CLOSE_BRACE().getText());
        return objectInArray;
    }
    @Override
    public ASTNode visitProperty(AngParser.PropertyContext ctx) {
        Property property=new Property();
        property.setKey(ctx.ID().getText());
        property.setColon(ctx.COLON().getText());
        property.setValue((ValueOfProperty) visit(ctx.valueOfProperty()));
        return property;
    }
    @Override
    public ASTNode visitValueOfProperty(AngParser.ValueOfPropertyContext ctx) {
        ValueOfProperty valueOfProperty=new ValueOfProperty();
        if (ctx.SingleLineString() != null) {
            String text = ctx.SingleLineString().getText();
            valueOfProperty.setStringValue(ctx.SingleLineString().getText());
            String value = text.startsWith("\"") && text.endsWith("\"") ?
                    text.substring(1, text.length() - 1) : text;
        }
        else if(ctx.NUMBER() != null) {
            valueOfProperty.setIntegerValue(Integer.parseInt(ctx.NUMBER().getText()));
            int num = Integer.parseInt(ctx.NUMBER().getText());
        }
        return valueOfProperty;
    }
    ////////////////////////////// end new

    @Override
    public ASTNode visitVariable(AngParser.VariableContext ctx) {
      Variable variable = new Variable();
        String variableType = "any";
        if(ctx.LET()!=null)
            variable.setModifier(ctx.LET().getText());

        if(ctx.CONST()!=null)
            variable.setModifier(ctx.CONST().getText());

        variable.setId(ctx.ID().getText());
        variable.setSemi_colon(ctx.SIME().getText());
        if(ctx.EQUAL()!=null){
        variable.setEqual(ctx.EQUAL().getText());

        }
        variable.setValue((VariableValue) visit(ctx.variableValue()));
        if (ctx.getChildCount() > 1) {
            String secondChildText = ctx.getChild(1).getText();
            if (secondChildText.equals("public") || secondChildText.equals("private")) {
                variable.setModifier(secondChildText);
            }
        }
        if (ctx.getChildCount() > 0) {
            String firstChildText = ctx.getChild(0).getText();
            if (firstChildText.equals("let") || firstChildText.equals("var") || firstChildText.equals("const")) {
                variable.setVisibility(firstChildText);
            }
        }
        if (ctx.DATATYPE_() != null) {

            variableType = ctx.DATATYPE_().getText();
        }

        variable.setName(ctx.ID().getText());

//        if (ctx.ID() != null) {
//            variable.setVvs((vv) visit(ctx.vv()));
//        }






        StringBuilder value = new StringBuilder();

        if (variable.getModifier() != null) {
            value.append(", modifier: ").append(variable.getModifier());
        }
        if (variable.getVisibility() != null) {
            value.append(", visibility: ").append(variable.getVisibility());
        }
//        if (variable.getVvs() != null) {
//            value.append(", vv: ").append(variable.getVvs().toString());
//        }

        String actualValue = ctx.variableValue().getText();
        value.append(actualValue);


       symbolTable.add(
               variable.getName(),
                variableType,
                "variable",
               "VariableMatchError"
               
       );
        return variable;
      }
//-------------------------//
    @Override
    public ASTNode visitVariableValue(AngParser.VariableValueContext ctx) {
        VariableValue value = new VariableValue();
        if(ctx.SingleLineString()!=null)
        value.setString(ctx.SingleLineString().getText());
        if(ctx.ID()!=null)
            value.setId(ctx.ID().getText());
        if(ctx.DECIMEL()!=null)
            value.setDecimal(Integer.parseInt(ctx.DECIMEL().getText()));
        if(ctx.array()!=null)
            value.setArray((Array) visit(ctx.array()));
        if(ctx.map()!=null)
            value.setMap((Map) visit(ctx.map()));
        if(ctx.thisCall()!=null)
            value.setThisCall((thisCall) visit(ctx.thisCall()));
        if(ctx.function()!=null)
            value.setFunction((function) visit(ctx.function()));
        if(!ctx.OPEN_PAREN().isEmpty())
            value.setOpen_paren(ctx.OPEN_PAREN().get(0).getText());
        if(!ctx.CLOSE_PAREN().isEmpty())
            value.setClose_paren(ctx.CLOSE_PAREN(0).getText());


        List<vv> vvs = new ArrayList<>();
        for (AngParser.VvContext vvContext : ctx.vv()) {
            if (vvContext != null) {
                vvs.add((vv) visit(vvContext));
            }
        }
        value.setVvs(vvs);



        StringBuilder valueStr = new StringBuilder();
        if (value.getString() != null) {
            valueStr.append("string: ").append(value.getString());
        }
        if (value.getId() != null) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("id: ").append(value.getId());
        }
        if (value.getDecimal() != null) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("decimal: ").append(value.getDecimal());
        }
        if (value.getArray() != null) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("array: ").append(value.getArray().toString());
        }
        if (value.getMap() != null) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("map: ").append(value.getMap().toString());
        }
        if (value.getThisCall() != null) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("thisCall: ").append(value.getThisCall().toString());
        }


        if (value.getFunction() != null) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("function: ").append(value.getFunction().toString());
        }
        if (!vvs.isEmpty()) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("vvs: ").append(vvs);
        }
        String inferredType = inferVariableValueType(value);

        symbolTable.add(
                "variable value",
                inferredType,
                valueStr.toString()
                
                );
        return value;

    }
    private String inferVariableValueType(VariableValue value) {
        if (value.getString() != null) return "string";
        if (value.getDecimal() != null) return "number";
        if (value.getArray() != null) return "array";
        if (value.getMap() != null) return "map";
        if (value.getId() != null) return "identifier";
        if (value.getVvs() != null && !value.getVvs().isEmpty()) return "nested";
        return "unknown";
    }

    @Override
    public ASTNode visitConstructor(AngParser.ConstructorContext ctx) {
      constructor constructor = new constructor();
        List<functionParam> functionParams = new ArrayList<>();

         List<String> access_modes=new ArrayList<>();
         if(ctx.PRIVATE() !=null){
             for (int i=0;i<ctx.PRIVATE().size();i++){
                 access_modes.add(ctx.PRIVATE().get(i).getText());
             }

         }
        if(ctx.PUBLIC() !=null){
            for (int i=0;i<ctx.PUBLIC().size();i++){
                access_modes.add(ctx.PUBLIC().get(i).getText());
            }
        }
        constructor.setAccess_modes(access_modes);
        if(ctx.functionParams()!=null){
            for (int i=0;i<ctx.functionParams().size();i++){
                functionParams.add((functionParam) visit(ctx.functionParams().get(i)));
            }
            constructor.setFunctionParams(functionParams);
        }


        constructor.setOpen_brack(ctx.OPEN_PAREN().getText());
constructor.setOpen_cur(ctx.OPEN_BRACE().getText());
constructor.setClose_brack(ctx.CLOSE_PAREN().getText());
constructor.setClose_cur(ctx.CLOSE_BRACE().getText());
constructor.setConstructor(ctx.CONSTRUCTOR().getText());
//      symbolTable.enterScope();
        if(ctx.functionBody()!=null){
        constructor.setFunctionBody((functionBody) visit(ctx.functionBody()));

        }


        StringBuilder valueStr = new StringBuilder();
        valueStr.append("Body:");

        if (constructor.getFunctionBody() != null) {
            if (valueStr.length() > 0) valueStr.append(", ");

//            valueStr.append("functionBody: ").append(constructor.getFunctionBody().toString());
            if(constructor.getFunctionBody().getFunctions() !=null){
            for (int i = 0; i < constructor.getFunctionBody().getFunctions().size(); i++) {
                valueStr.append("function_name: ").append(constructor.getFunctionBody().getFunctions().get(i).getName());
            }
            }

        }
        StringBuilder error_string =new StringBuilder();
        symbolTable.add(
                "constructor",
                "constructor", // or "function" if you want to be generic
                valueStr.toString()
                
        );
        symbolTable.add(
                "constructor_functions",
                "constructor", // or "function" if you want to be generic
                valueStr.toString().contains("function_name: ngOnInit") ? "function_name: ngOnInit" : valueStr.toString(),
                error_string.append("InitFunctionError").toString()

        );
//        symbolTable.exitScope();
        return constructor;
    }

    @Override
    public ASTNode visitVv(AngParser.VvContext ctx) {
        vv vv = new vv();
        vv.setString(ctx.ID().getText());

        symbolTable.add("vv", "string", "string: " + vv.getString() );
        return vv;
    }

    @Override
    public ASTNode visitFunction(AngParser.FunctionContext ctx) {
       function fun = new function();
       fun.setOpen_paren(ctx.OPEN_PAREN().getText());
       fun.setClose_paren(ctx.CLOSE_PAREN().getText());
       fun.setOpen_brace(ctx.OPEN_BRACE().getText());
       fun.setClose_brace(ctx.CLOSE_BRACE().getText());


       symbolTable.enterScope();
       if (ctx.ID() != null) {
           fun.setName(ctx.ID().getText());
       }
        String functionscopeName = ctx.ID() != null ? ctx.ID().getText() : "anynomous function";
//       scopeStack.push(functionscopeName);
        List<functionParam> params = new ArrayList<>();
        for (AngParser.FunctionParamsContext paramsContext : ctx.functionParams()) {
            if (paramsContext != null) {
                params.add((functionParam) visit(paramsContext));
            }
        }
        fun.setFunctionParams(params);
      if (ctx.vv() != null) {
          fun.setVv((vv) visit(ctx.vv()));
      }
        List<dd> dds = new ArrayList<>();

        if (ctx.functionBody() != null) {
            fun.setFunctionBody((functionBody) visit(ctx.functionBody()));
        }


        StringBuilder valueStr = new StringBuilder();
        valueStr.append("name: ").append(fun.getName());
        if (!params.isEmpty()) {
            valueStr.append(", params: ").append(params);
        }
        if (fun.getVv() != null) {
            valueStr.append(", vv: ").append(fun.getVv());
        }
        if (!dds.isEmpty()) {
            valueStr.append(", dds: ").append(dds);
        }
        if (fun.getFunctionBody() != null) {
            valueStr.append(", functionBody: ").append(fun.getFunctionBody());
        }
        if (fun.getReturnStatement() != null) {
            valueStr.append(", returnStatement: ").append(fun.getReturnStatement());
        }
        if (fun.getReturnStatement() != null){
            symbolTable.add(
                fun.getName(),
                "function",
                 fun.getReturnStatement().toString()
        );}
        else  symbolTable.add(
                fun.getName(),
                "function",
              "void");
    symbolTable.exitScope();
//scopeStack.pop();
        return fun;
    }



    @Override
    public ASTNode visitFunctionParams(AngParser.FunctionParamsContext ctx) {
        functionParam param = new functionParam();

//        String scopeName =  + ".params";
//         scopeStack.push(scopeName);
        param.setVv((vv) visit(ctx.vv()));
        if (ctx.ID() != null) {
            param.setId(ctx.ID().getText());
        }
        if(ctx.DATATYPE_()!=null)
            param.setDt(ctx.DATATYPE_().getText());
        if(ctx.COLON()!=null){
    param.setColon(ctx.COLON().getText());
        }
        symbolTable.add(
                param.getVv().toString(),
                param.getType(),
                param.getVv().getString()
        );
//scopeStack.pop();
        return param;

    }
    @Override
    public ASTNode visitFunctionBody(AngParser.FunctionBodyContext ctx) {
        functionBody body = new functionBody();
        List<String > equals=new ArrayList<>();

        // Create a unique scope for the function body
        String functionBodyscopeName = "functionBody:" + ctx.getParent().getText(); // Use function context or a unique identifier
//      scopeStack.push(functionBodyscopeName);

if(ctx.function() != null){
    List<function> functions = new ArrayList<>();
    for(int i=0 ; i<ctx.function().size(); i++){
        functions.add( (function) visit(ctx.function(i)));
    }
    body.setFunctions(functions);
}
if(ctx.returnStatement()!=null)
    body.setReturnStatement((returnStatement) visit(ctx.returnStatement()));

        if(!ctx.EQUAL().isEmpty())
        {
            for (int i=0;i<ctx.EQUAL().size();i++){
                equals.add(ctx.EQUAL(i).getText());
            }
            body.setEqual(equals.get(0));
        }
if(ctx.litechain()!=null){
    List<LiteChain> liteChains=new ArrayList<>();
    for(int i=0 ; i<ctx.litechain().size(); i++){
        liteChains.add( (LiteChain) visit(ctx.litechain(i)));
    }
    body.setLiteChains(liteChains);

}

        // Handle variables in function body
        List<Variable> variables = new ArrayList<>();
        for (AngParser.VariableContext variableContext : ctx.variable()) {
            if (variableContext != null) {
                variables.add((Variable) visit(variableContext));
            }
        }
        body.setVariables(variables);

        // Handle function calls

        // Handle print statements
        List<Print> prints = new ArrayList<>();
        for (AngParser.PrintContext printContext : ctx.print()) {
            if (printContext != null) {
                prints.add((Print) visit(printContext));
            }
        }
        body.setPrints(prints);

        // Handle this calls
        List<thisCall> thisCalls = new ArrayList<>();
        for (AngParser.ThisCallContext thisCallContext : ctx.thisCall()) {
            if (thisCallContext != null) {
                thisCalls.add((thisCall) visit(thisCallContext));
            }
        }
        body.setThisCalls(thisCalls);




        StringBuilder valueStr = new StringBuilder();
        if (!variables.isEmpty()) {
            valueStr.append("variables: ").append(variables);
        }

        if (!prints.isEmpty()) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("prints: ").append(prints);
        }
        if (!thisCalls.isEmpty()) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("thisCalls: ").append(thisCalls);
        }
        symbolTable.add(
                "function body",
                "Body",
                "function value"
        );



//scopeStack.pop();
        return body;
    }


    @Override
    public ASTNode visitThisCall(AngParser.ThisCallContext ctx) {
        thisCall call= new thisCall();
        List<String > ids=new ArrayList<>(),chaindots=new ArrayList<>();
        if(ctx.THIS()!=null)
            call.setThis1(ctx.THIS().getText());
        if(ctx.DOT()!=null){
            for (int i = 0; i < ctx.DOT().size(); i++) {
                chaindots.add(ctx.DOT(i).getText());
            }
            call.setDots(chaindots);
        }
        if(ctx.ID() != null){
            for (int i = 0; i < ctx.ID().size(); i++) {
                    ids.add(ctx.ID(i).getText());
            }
            call.setIds(ids);
        }
//        call.setId(ctx.ID().toString());

        if (ctx.variableValue() != null) {
            call.setVariableValues((VariableValue) visit(ctx.variableValue()));
        }

        List<dotdot> dots = new ArrayList<>();
        for (AngParser.DotdotContext dotdotContext : ctx.dotdot()) {
            if (dotdotContext != null) {
                dots.add((dotdot) visit(dotdotContext));
            }
        }
        call.setDotdots(dots);

        StringBuilder valueStr = new StringBuilder();

        // Add ID
        if (call.getIds() != null) {
            valueStr.append("id: ").append(call.getIds());
        }

        // Add variable values
        if (call.getVariableValues() != null) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("variableValues: ").append(call.getVariableValues());
        }

        // Add dotdot elements
        if (!dots.isEmpty()) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("dotdots: ").append(dots);
        }
        StringBuilder error_string = new StringBuilder();
        symbolTable.add(
                "this Call"  + ThreadLocalRandom.current().nextInt(1,100),
                call.getType(),
                call.getIds().get(0),
                error_string.append("VariableDefHtmlMatchError").toString()
        );
        return call;
    }

    @Override
    public ASTNode visitDotdot(AngParser.DotdotContext ctx) {
        dotdot dot = new dotdot();

        if (ctx.ID() != null) {
            dot.setId(ctx.ID().getText());
        }
        dot.setOpen_paren(ctx.OPEN_PAREN().getText());
        dot.setClose_paren(ctx.CLOSE_PAREN().getText());

        if (ctx.SingleLineString() != null && !ctx.SingleLineString().isEmpty()) {
            List<String> strings = ctx.SingleLineString().stream()
                    .map(ParseTree::getText).collect(toList());
            dot.setStrings(strings);
        }

        List<vv> vvs = new ArrayList<>();
        List<AngParser.VvContext> vvContexts = (List<AngParser.VvContext>) ctx.vv();
        for (AngParser.VvContext vvContext : vvContexts) {
            if (vvContext != null) {
                vvs.add((vv) visit(vvContext));
            }
        }
        dot.setVvs(vvs);


        StringBuilder valueStr = new StringBuilder();

        if (dot.getId() != null) {
            valueStr.append("id: ").append(dot.getId());
        }

        if (dot.getStrings() != null && !dot.getStrings().isEmpty()) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("strings: ").append(dot.getStrings());
        }

        if (!dot.getVvs().isEmpty()) {
            if (valueStr.length() > 0) valueStr.append(", ");
            valueStr.append("vvs: ").append(dot.getVvs());
        }

if (dot.getId() != null && !dot.getId().isEmpty()){
        symbolTable.add(
              "dot" + dot.getId(),
                "dot dot",
                valueStr.toString()
                
        );
}else
    symbolTable.add(
            "dot",
            "dot dot",
            valueStr.toString()
            
    );

        return dot;
    }

    @Override
    public ASTNode visitPrint(AngParser.PrintContext ctx) {
        Print print = new Print();
        if (ctx.SingleLineString() != null) {
            print.setString(ctx.SingleLineString().getText());
        }
        if (ctx.thisCall() !=null) {
            print.setThisCall((thisCall) visit(ctx.thisCall()));
        }

        StringBuilder value = new StringBuilder();

        if (print.getString() != null) {
            value.append("string: ").append(print.getString());
        }

        if (print.getThisCall() != null) {
            if (value.length() > 0) value.append(", ");
            value.append("thisCall: ").append(print.getThisCall());
        }

      symbolTable.add(
              print.getString(),
              "Print ",
              value.toString()
              
      );
        return print;
    }

    @Override
    public ASTNode visitFunctioncall(AngParser.FunctioncallContext ctx) {
        FunctionCall functionCall=new FunctionCall();
        List<String>ids =new ArrayList<>();
        functionCall.setOpen_br(ctx.OPEN_PAREN().getText());
        functionCall.setClose_br(ctx.CLOSE_PAREN().getText());
        functionCall.setSemi_colon(ctx.SIME().getText());
    if ((ctx.arrowfunction() !=null)){
        functionCall.setArrowFunction((ArrowFunction) visit(ctx.arrowfunction()));
    }
    if(ctx.ID()!=null){
        for (int i=0;i<ctx.ID().size();i++){
            ids.add(ctx.ID().get(i).getText());
        }
        functionCall.setIds(ids);
    }

    // add to symbol table here

        return functionCall;
    }

    @Override
    public ASTNode visitArrowfunction(AngParser.ArrowfunctionContext ctx) {

        ArrowFunction arrowFunction=new ArrowFunction();
        List<String> ids = new ArrayList<>();
        arrowFunction.setArrow(ctx.ARROW().getText());
arrowFunction.setOperator(ctx.STRONGEQUAL() == null ?ctx.NEQUAL().getText() : ctx.STRONGEQUAL().getText() );
        for(int i=0;i<ctx.ID().size();i++){
            ids.add(ctx.ID().get(i).getText());
        }
        arrowFunction.setIds(ids);
        arrowFunction.setThisCall((thisCall) visit(ctx.thisCall()));

        // add to symbol table here

        return arrowFunction;
    }

    @Override
    public ASTNode visitLitechain(AngParser.LitechainContext ctx) {

        LiteChain liteChain=new LiteChain();
        List<String> ids=new ArrayList<>();
        if(ctx.THIS()!=null){
            liteChain.setThis1(ctx.THIS().getText());
        }
        for (int i=0;i<ctx.ID().size();i++){
            ids.add(ctx.ID().get(i).getText());
        }
        liteChain.setIds(ids);
        liteChain.setDot(ctx.DOT().getText());
        liteChain.setFunctionCall((FunctionCall) visit(ctx.functioncall()));

        // add to symbol table here
        return liteChain;
    }

    @Override
    public ASTNode visitReturnStatement(AngParser.ReturnStatementContext ctx) {
        returnStatement statement = new returnStatement();
            statement.setReturn1(ctx.RETURN().getText());
       if (ctx.litechain() != null){
           statement.setLiteChain((LiteChain) visit(ctx.litechain()));
       }
       if (ctx.ID() != null) {
           statement.setId(ctx.ID().getText());
       }
       if (ctx.SingleLineString() != null) {
           statement.setString(ctx.SingleLineString().getText());
       }
       if (ctx.DECIMEL() != null) {
           statement.setDecimal(Integer.parseInt(ctx.DECIMEL().getText()));
       }
       if (ctx.array() != null) {
           statement.setArray((Array) visit(ctx.array()));
       }

        StringBuilder value = new StringBuilder();

        if (statement.getId() != null) {
            value.append("id: ").append(statement.getId());
        }
        if (statement.getString() != null) {
            if (value.length() > 0) value.append(", ");
            value.append("string: ").append(statement.getString());
        }
        if (statement.getDecimal() != null) {
            if (value.length() > 0) value.append(", ");
            value.append("decimal: ").append(statement.getDecimal());
        }
        if (statement.getArray() != null) {
            if (value.length() > 0) value.append(", ");
            value.append("array: ").append(statement.getArray());
        }
        if (statement.getLiteChain() != null) {
            if (value.length() > 0) value.append(", ");
            value.append("thisCall: ").append(statement.getLiteChain());
        }
        String name = statement.getId() != null ? statement.getId() :
                statement.getString() != null ? statement.getString() :
                        statement.getDecimal() != null ? statement.getDecimal().toString() :
                                statement.getLiteChain() != null ? statement.getLiteChain().getIds().toString():
                                        "anonymousReturn";

        symbolTable.add(
                name,
                "return",
                value.toString()
                
        );

        return statement;
    }

    @Override
    public ASTNode visitHtml(AngParser.HtmlContext ctx) {
       html html = new html();
    List<html> htmls = new ArrayList<>();
        List<String> Ids = new ArrayList<>();
        List<String> open_bracks = new ArrayList<>();
        List<String> close_bracks = new ArrayList<>();
        List<String> single_strings = new ArrayList<>();

    if(ctx.html_open() != null){
        html.setHtmlOpen( (HtmlOpen) visit(ctx.html_open()));
    }
    if (ctx.html_close() != null){
       html.setHtmlClose((HtmlClose) visit(ctx.html_close()));

    }
       if(ctx.html_single_line() != null)
       {
           html.setHtmlSingleLine((HtmlSingleLine) visit(ctx.html_single_line()));
       }
       if(ctx.html() != null){
           for (int i =0 ; i< ctx.html().size() ; i++){
               htmls.add((html) visit(ctx.html(i)));
           }
           html.setHtmls(htmls);
       }
       if(ctx.ID() != null){

           for (int i =0 ; i< ctx.ID().size() ; i++){
               Ids.add(ctx.ID(i).getText());
           }
           html.setIds(Ids);
       }
       if(ctx.thisCall() != null){
           html.setThisCall((thisCall) visit(ctx.thisCall()));
       }
       if(ctx.OPEN_BRACE() != null){
           for(int i=0;i<ctx.OPEN_BRACE().size();i++){
               open_bracks.add(ctx.OPEN_BRACE(i).getText());
           }
           html.setOpen_bracks(open_bracks);
       }
        if(ctx.CLOSE_BRACE() != null){
            for(int i=0;i<ctx.CLOSE_BRACE().size();i++){
                close_bracks.add(ctx.CLOSE_BRACE(i).getText());
            }
            html.setClose_bracks(close_bracks);
        }
        if(ctx.SingleLineString() !=null){
            for(int i=0;i<ctx.SingleLineString().size();i++){
                single_strings.add(ctx.SingleLineString(i).getText());
            }
            html.setSinglestring(single_strings);
        }

//       html.setTagName(ctx.SYNTAX().toString());
//       html.setBody((htmlBody) visit(ctx.htmlBody()));
//       html.setDot((htmlDot) visit(ctx.htmlDot()));
//       html.setVar((htmlVar) visit(ctx.htmlVar()));
//        List<html> htmls = new ArrayList<>();
//        for (AngParser.HtmlContext htmlContext : ctx.html()) {
//            if (htmlContext != null) {
//                htmls.add((html) visit(htmlContext));
//            }
//        }
//        htmls.add(html);
//        if (ctx.ID() != null && !ctx.ID().isEmpty()) {
//            List<String> strings = ctx.ID().stream()
//                    .map(ParseTree::getText).collect(toList());
//            html.setIds(strings);
//
//        }
//        html.setHtmlInside((htmlInside) visit(ctx.htmlinside()));
//
//        StringBuilder value = new StringBuilder();
//
//        if (html.getIds() != null && !html.getIds().isEmpty()) {
//            value.append("ids: ").append(html.getIds());
//        }
//
//        if (html.getTagName() != null) {
//            value.append(", tagName: ").append(html.getTagName());
//        }
//        if (html.getBody() != null) {
//            value.append(", body: ").append(html.getBody());
//        }
//        if (html.getHtmlInside() != null) {
//            value.append(", htmlInside: ").append(html.getHtmlInside());
//        }
//        String name = html.getTagName() != null ? html.getTagName() :
//                (html.getIds() != null && !html.getIds().isEmpty()) ? html.getIds().get(0) :
//                        "anonymousHtml";
//
        symbolTable.add(
                "html",
                "html ",
                htmls.toString()
        );

        return html;
    }

    @Override
    public ASTNode visitRouter_link(AngParser.Router_linkContext ctx) {
        RouterLink routerLink=new RouterLink();
        routerLink.setOpen_seq(ctx.OPEN_SQUARE().getText());
        routerLink.setRouter_link(ctx.ROUTERLINK().getText());
        routerLink.setClose_seq(ctx.CLOSE_SQUARE().getText());
        routerLink.setEqual(ctx.EQUAL().getText());
        routerLink.setSinglestring(ctx.SingleLineString().getText());

        symbolTable.add(
                "router_link",
                "router_link ",
                routerLink.toString()
        );

        return routerLink;
    }

    @Override
    public ASTNode visitHtml_open(AngParser.Html_openContext ctx) {
         List<htmlClass> htmlClasses = new ArrayList<>();
         List<NgFor> ngForList = new ArrayList<>();
         List<NgIf> ngIfList = new ArrayList<>();
         List<Click> clickList = new ArrayList<>();
         List<RouterLink>routerLinks= new ArrayList<>();
        HtmlOpen htmlOpen = new HtmlOpen();
        htmlOpen.setJsx_open(ctx.JSX_OPEN().getText());
        htmlOpen.setSyntax(ctx.SYNTAX().getText());
        htmlOpen.setJsx_close(ctx.JSX_CLOSE().getText());
    if(ctx.htmlClass() != null){
        for (AngParser.HtmlClassContext htmlClassCtx : ctx.htmlClass()) {
            htmlClasses.add((htmlClass) visit(htmlClassCtx));
        }
        htmlOpen.setHtmlClasses(htmlClasses);
    }
    if(ctx.router_link()!=null){
        for (int i=0;i<ctx.router_link().size();i++){
            routerLinks.add((RouterLink) visit(ctx.router_link(i)));
        }
htmlOpen.setRouterLinks(routerLinks);
    }
    if(ctx.ngFor() != null){
        for (AngParser.NgForContext ngForCtx : ctx.ngFor()) {
            ngForList.add((NgFor) visit(ngForCtx));
        }
       htmlOpen.setNgForList(ngForList);
    }
    if(ctx.ngIf() != null){
        for (AngParser.NgIfContext ngIfCtx : ctx.ngIf()) {
            ngIfList.add( (NgIf) visit(ngIfCtx));
        }
        htmlOpen.setNgIfList(ngIfList);
    }
if(ctx.click() != null){
        for (AngParser.ClickContext clickCtx : ctx.click()) {
            clickList.add((Click) visit(clickCtx));
        }
    htmlOpen.setClickList(clickList);
}

        symbolTable.add(
                "html_open",
                "html_open ",
                htmlOpen.toString()
        );

        return htmlOpen;
    }

    @Override
    public ASTNode visitHtml_close(AngParser.Html_closeContext ctx) {
            HtmlClose htmlClose=new HtmlClose();
            htmlClose.setJsxClose(ctx.JSX_CLOSE().getText());
            htmlClose.setJsxOpen(ctx.JSX_OPEN().getText());
            htmlClose.setSyntax(ctx.SYNTAX().getText());
            htmlClose.setJsxSlash(ctx.JSX_SLASH().getText());

        symbolTable.add(
                "html_close",
                "html_close ",
                htmlClose.toString()
        );
        return htmlClose;
    }

    @Override
    public ASTNode visitHtml_single_line(AngParser.Html_single_lineContext ctx) {

        HtmlSingleLine htmlSingleLine=new HtmlSingleLine();
         List<htmlClass> htmlClasses = new ArrayList<>();
         List<Src> srcAttributes = new ArrayList<>();

        if(ctx.htmlClass() != null){
            for (int i = 0; i< ctx.htmlClass().size();i++){
                htmlClasses.add((htmlClass) visit(ctx.htmlClass(i)));
            }
            htmlSingleLine.setHtmlClasses(htmlClasses);
        }
        if(ctx.alt() != null){
            htmlSingleLine.setAlt((Alt) visit(ctx.alt()));
        }
        if(ctx.src() != null){
            for (int i = 0; i< ctx.src().size();i++){
                srcAttributes.add( (Src) visit(ctx.src(i)));
            }
            htmlSingleLine.setSrcAttributes(srcAttributes);
        }

        htmlSingleLine.setJsxOpen(ctx.JSX_OPEN().getText());
        htmlSingleLine.setJsxClose(ctx.JSX_CLOSE().getText());
        htmlSingleLine.setJsxSlash(ctx.JSX_SLASH().getText());
        htmlSingleLine.setJsxSlash(ctx.JSX_SLASH().getText());
        htmlSingleLine.setSyntax(ctx.SYNTAX().getText());


        symbolTable.add(
                "html_single_line",
                "html_single_linee ",
                htmlSingleLine.toString()
        );


        return new HtmlSingleLine();
    }

    @Override
    public ASTNode visitNgIf(AngParser.NgIfContext ctx) {
        NgIf ngIf = new NgIf();
        ngIf.setMulti(ctx.MULTI().getText());
        ngIf.setNgIf(ctx.NGIF().getText());
        ngIf.setEqual(ctx.EQUAL().getText());
        ngIf.setSingleLineString(ctx.SingleLineString().getText());
        symbolTable.add(
                "ngIf",
                "ngIf ",
                ngIf.toString()
        );

        return ngIf;
    }

    @Override
    public ASTNode visitNgFor(AngParser.NgForContext ctx) {


        NgFor ngFor = new NgFor();
        List<String> ids = new ArrayList<>();
        ngFor.setMulti(ctx.MULTI().getText());
        ngFor.setNgFor(ctx.NGFOR().getText());
        ngFor.setEqual(ctx.EQUAL().getText());
        ngFor.setLet(ctx.LET().getText());
        ngFor.setOf(ctx.OF().getText());

        StringBuilder error_string = new StringBuilder();
        StringBuilder variables = new StringBuilder();

        for (int i = 0; i < ctx.ID().size(); i++) {
            ids.add(ctx.ID(i).getText());
            variables.append(ctx.ID(i).getText());

        }
        ngFor.setIds(ids);
        symbolTable.add(
                "ngFor",
                "ngFor",
                ngFor.toString(),
                error_string.append("NgInterfaceImportError").toString()
        );
        error_string.setLength(0);


           symbolTable.add(
                "ngFor_variable_list",
                "ngFor",
                   ctx.ID(1).getText(),
                   error_string.append("VariableMatchError").toString()
        );
           symbolTable.add(
                "ngFor_variable_singular",
                "ngFor",
                   ctx.ID(0).getText(),
                   error_string.append("VariableDefHtmlMatchError").toString()
        );


        return ngFor;
    }

    @Override
    public ASTNode visitSrc(AngParser.SrcContext ctx) {
        Src src = new Src();
        src.setOpenSquare(ctx.OPEN_SQUARE().getText());
        src.setSrc(ctx.SRC().getText());
        src.setCloseSquare(ctx.CLOSE_SQUARE().getText());
        src.setEqual(ctx.EQUAL().getText());
        src.setSingleLineString(ctx.SingleLineString().getText());

        symbolTable.add(
                "src",
                "src ",
                src.toString()
        );
        return src;
    }

    @Override
    public ASTNode visitClick(AngParser.ClickContext ctx) {
        Click click = new Click();
        click.setOpen_prack(ctx.OPEN_PAREN().getText());
        click.setClick(ctx.CLICKK().getText());
        click.setClose_prack(ctx.CLOSE_PAREN().getText());
        click.setEqual(ctx.EQUAL().getText());
        click.setText(ctx.SingleLineString().getText());

        symbolTable.add(
                "click",
                "click ",
                click.toString()
        );
        return click;
    }

    @Override
    public ASTNode visitAlt(AngParser.AltContext ctx) {
        Alt alt = new Alt();
        alt.setOpen_seq(ctx.OPEN_SQUARE().getText());
        alt.setAlt(ctx.ALT().getText());
        alt.setClose_seq(ctx.CLOSE_SQUARE().getText());
        alt.setEqual(ctx.EQUAL().getText());
        alt.setSinglestring(ctx.SingleLineString().getText());

        symbolTable.add(
                "alt",
                "alt ",
                alt.toString()
        );
        return alt;
    }



    //    @Override
//    public htmlDot visitHtmlDot(AngParser.HtmlDotContext ctx) {
//
//        htmlDot dot = new htmlDot();
//        List<TerminalNode> ids = ctx.ID();
//        if (ids.size() == 2) {
//
//            String idLeft = ids.get(0).getText();
//            String idRight = ids.get(1).getText();
//            dot.setIdLeft(idLeft);
//            dot.setIdright(idRight);
//        } else if (ids.isEmpty()) {
//
//            dot.setIdLeft(null);
//            dot.setIdright(null);
//        } else {
//
//            throw new IllegalStateException("call fun must have either two IDs (idLeft and idRight) or none.");
//        }
//
//        StringBuilder value = new StringBuilder();
//
//        if (dot.getIdLeft() != null) {
//            value.append("idLeft: ").append(dot.getIdLeft());
//        }
//        if (dot.getIdright() != null) {
//            if (!value.isEmpty()) value.append(", ");
//            value.append("idRight: ").append(dot.getIdright());
//        }
//
//        if (value.isEmpty()) {
//            value.append("No IDs defined");
//        }
//        String name;
//        if (dot.getIdLeft() != null && dot.getIdright() != null) {
//            name = dot.getIdLeft() + "." + dot.getIdright();
//        } else {
//            name = "htmlDot_anon"; // fallback if no IDs
//        }
//       symbolTable.add(name,"html_dot",value.toString());
//
//        return dot;
//    }
//
//    @Override
//    public htmlVar visitHtmlVar(AngParser.HtmlVarContext ctx) {
//        htmlVar var = new htmlVar();
//        var.setId(ctx.ID().getText());
//
//
//        String value = (var.getId() != null) ? "id: " + var.getId() : "No ID defined";
//       symbolTable.add(ctx.ID().getText(),"html var",value.toString());
//        return var;
//    }
//
//    @Override
//    public htmlInside visitHtmlinside(AngParser.HtmlinsideContext ctx) {
//
//        htmlInside inside = new htmlInside();
//       if (ctx.sy() != null) {
//           inside.setSy((sy) visit(ctx.sy()));
//       }
//        List<htmlId> ids = new ArrayList<>();
//        for (AngParser.HtmlIDContext idContext : ctx.htmlID()) {
//            if (idContext != null) {
//                ids.add((htmlId) visit(idContext));
//            }
//        }
//        inside.setHtmlIds(ids);
//        List<htmlClass> classes = new ArrayList<>();
//        for (AngParser.HtmlClassContext classContext : ctx.htmlClass()) {
//            if (classContext != null) {
//                classes.add((htmlClass) visit(classContext));
//            }
//        }
//        inside.setHtmlClasses(classes);
//
//
//        StringBuilder value = new StringBuilder();
//        if (inside.getSy() != null) {
//            value.append("sy: ").append(inside.getSy());
//        }
//
//        if (!ids.isEmpty()) {
//            if (value.length() > 0) value.append(", ");
//            value.append("ids: ").append(ids);
//        }
//
//        if (!classes.isEmpty()) {
//            if (value.length() > 0) value.append(", ");
//            value.append("classes: ").append(classes);
//        }
//        String name = "htmlInside_" + (ids.isEmpty() ? "anon" : ids.get(0).getId());
//
//        symbolTable.add(name,"html_inside",value.toString());
//        return inside;
//    }
//
//    @Override
//    public htmlId visitHtmlID(AngParser.HtmlIDContext ctx) {
//
//        htmlId id= new htmlId();
//        if (ctx.MULTI() != null) {
//            id.setIsMulti(ctx.MULTI().getText());
//        }
//        id.setId(ctx.ID().getText());
//        id.setValue2((Value2) visit(ctx.value2()));
//
//
//        StringBuilder value = new StringBuilder();
//        value.append("id: ").append(id.getId());
//
//        if (id.getIsMulti() != null) {
//            value.append(", isMulti: ").append(id.getIsMulti());
//        }
//
//        if (id.getValue2() != null) {
//            value.append(", value2: ").append(id.getValue2());
//        }
//       symbolTable.add(ctx.ID().getText(),"html_id",
//               value.toString());
//        return id;
//    }
//
    @Override
    public ASTNode visitHtmlClass(AngParser.HtmlClassContext ctx) {
      htmlClass htmlClass = new htmlClass();
        htmlClass.setEqual(ctx.EQUAL().getText());
      htmlClass.setClassName(ctx.CLASS().getText());
      htmlClass.setValue2((Value2) visit(ctx.value2()));

        StringBuilder value = new StringBuilder();
        value.append("className: ").append(htmlClass.getClassName());

        if (htmlClass.getValue2() != null) {
            value.append(", value2: ").append(htmlClass.getValue2());
        }

     symbolTable.add(htmlClass.getClassName(),"html_class",value.toString());
        return htmlClass;
    }

    @Override
    public ASTNode visitName(AngParser.NameContext ctx) {
      Name name =new Name();
      name.setId(ctx.ID().getText());


        StringBuilder value = new StringBuilder();
        value.append("id: ").append(name.getId());

       symbolTable.add(ctx.ID().getText(),"Sy",value.toString());

        return name;
    }

    @Override
    public ASTNode visitValue2(AngParser.Value2Context ctx) {
        Value2 value2 = new Value2();

        if (ctx.attributeValue() != null) {
            value2.setAttributeValue((attributeValue) visit(ctx.attributeValue()));
        }
        List<TerminalNode> ids = ctx.ID();
        if (ids.size() == 2) {

            String idLeft = ids.get(0).getText();
            String idRight = ids.get(1).getText();
            value2.setIdLeft(idLeft);
            value2.setIdRight(idRight);
        } else if (ids.isEmpty()) {

            value2.setIdLeft(null);
            value2.setIdRight(null);
        } else {

            throw new IllegalStateException("call fun must have either two IDs (idLeft and idRight) or none.");
        }



        StringBuilder value = new StringBuilder();
        if (value2.getIdLeft() != null) {
            value.append("idLeft: ").append(value2.getIdLeft());
        }
        if (value2.getIdRight() != null) {
            if (!value.isEmpty()) value.append(", ");
            value.append("idRight: ").append(value2.getIdRight());
        }

        if (value2.getAttributeValue() != null) {
            if (!value.isEmpty()) value.append(", ");
            value.append("attributeValue: ").append(value2.getAttributeValue());
        }
        symbolTable.add(value2.getClass().getSimpleName(), "Value2", value.toString() );



        return value2;

    }


    @Override
    public ASTNode visitAttributeValue(AngParser.AttributeValueContext ctx) {
   attributeValue attributeValue = new attributeValue();
   if (ctx.SingleLineString() != null) {
       attributeValue.setString(ctx.SingleLineString().getText());
   }
   if (ctx.ID() != null) {
       attributeValue.setId(ctx.ID().getText());
   }
   if (ctx.NUMBER() != null) {
       attributeValue.setNumber(ctx.NUMBER().getText());
   }


        StringBuilder value = new StringBuilder();
        if (attributeValue.getString() != null) {
            value.append("string: ").append(attributeValue.getString());
        }
        if (attributeValue.getId() != null) {
            if (value.length() > 0) value.append(", ");
            value.append("id: ").append(attributeValue.getId());
        }
        if (attributeValue.getNumber() != null) {
            if (value.length() > 0) value.append(", ");
            value.append("number: ").append(attributeValue.getNumber());
        }

        symbolTable.add(attributeValue.getClass().getSimpleName(), "AttributeValue", value.toString() );

        return attributeValue;

    }

    @Override
    public ASTNode visitCssCode(AngParser.CssCodeContext ctx) {
      cssCode code = new cssCode();

        List<cssKey> keys = new ArrayList<>();
        for (AngParser.CssKeyContext cssKeyContext : ctx.cssKey()) {
            if (cssKeyContext != null) {
                cssKey key = (cssKey) visit(cssKeyContext);
                keys.add(key);


                if (key.getNames() != null) {
                    for (Name name :key.getNames()) {
                      symbolTable.add(
                              "csskay_sy",
                              "cssKey",
                              "sy:" + name.toString()
                              
                      );
                    }
                }else{
                    symbolTable.add( "csskay_sy",
                            "cssKey",
                            "sy: Empty"
                            );
                }

            }
        }
        code.setCssKeys(keys);
        List<cssInner> inners = new ArrayList<>();
        for (AngParser.CssInnerContext innerContext : ctx.cssInner()) {
            if (innerContext != null) {
                cssInner inner = (cssInner) visit(innerContext);
                inners.add(inner);

                if (inner.getId() != null) {
                    String name = (inner.getId() != null) ? inner.getId() : "anonymous";
                    String value = "id: " + name;
                    symbolTable.add(
                            name,
                            "cssInner",
                            value
                            
                    );
                }

            }
        }
        code.setCssInners(inners);
        // Optional: Log cssCode itself if needed
        symbolTable.add(
                "cssCodeBlock",
                "cssCode",
                "cssKeys: " + keys.size() + ", cssInners: " + inners.size()
                
        );

        return code;
    }

    @Override
    public ASTNode visitCssInner(AngParser.CssInnerContext ctx) {
        cssInner inner = new cssInner();
        inner.setCssKey((cssKey) visit(ctx.cssKey()));
        if (ctx.ID() != null) {
            inner.setId(ctx.ID().getText());
        }
        if (ctx.NUMBER() != null && !ctx.NUMBER().isEmpty()) {
            List<String> strings = ctx.NUMBER().stream()
                    .map(ParseTree::getText).map(String::valueOf).collect(Collectors.toList());
            inner.setNumbers(strings);
        }
        inner.setNumber(ctx.NUMBER().toString());
        String idValue = inner.getId() != null ? inner.getId() : "anonymous";
        String numberStr = (inner.getNumber() != null) ? ", numbers: " + inner.getNumber() : "";

        symbolTable.add(idValue,"cssInner","id:" + idValue +numberStr);
       return inner;

    }

    @Override
    public ASTNode visitCssKey(AngParser.CssKeyContext ctx) {
        cssKey key = new cssKey();
        List<Name> names = new ArrayList<>();
        for (AngParser.NameContext syContext : ctx.name()) {
            if (syContext != null) {
                names.add((Name) visit(syContext));
            }
        }
        key.setNames(names);

        StringBuilder syValues = new StringBuilder();
        for (Name n: names) {
            if (syValues.length() > 0) syValues.append(", ");
            syValues.append(n.toString());
        }
        symbolTable.add(
                "cssKey",
                "cssKey",
                "sy values :" +syValues.toString()
                
        );

        return key;
    }


    @Override
    public ASTNode visitInterfaceCode(AngParser.InterfaceCodeContext ctx) {
       interfaceCode interfaceCode = new interfaceCode();
         Name name = (Name) visit(ctx.name());
         symbolTable.enterScope();
       interfaceCode.setName(name);

        String interfacescope = name != null ? name.toString() : "anonymous_interface";

        if (ctx.ID() != null && !ctx.ID().isEmpty()) {
            List<String> strings = ctx.ID().stream()
                    .map(ParseTree::getText).collect(toList());
            interfaceCode.setIds(strings);
            for (String id : strings) {
                symbolTable.add(id, "interface_id", "Part of interface " + interfacescope );
            }
        }
        List<vv> vvs = new ArrayList<>();
        for (AngParser.VvContext vvContext : ctx.vv()) {
            if (vvContext != null) {
                vv member = (vv) visit(vvContext);
                symbolTable.add(member.getString(), "interface_member", member.toString() );

            }
        }
        interfaceCode.setMembers(vvs);
        symbolTable.add(interfacescope,"interface","Interface definition");
        symbolTable.exitScope();
        return interfaceCode;
    }
//this for print AST


    private int level = 0;


//    @Override
//    public ASTNode visit(ParseTree tree) {
//        if (tree == null) return null;
//
//        String indent = " ".repeat(level);
//        if (tree.getClass().getSimpleName().equals("TerminalNodeImpl")) {
//             String text = tree.getText();
//            System.out.println(indent + text);
//
//
//            return null;
//        }
//
//        System.out.println(indent + tree.getClass().getSimpleName() + ": ");
//       if (tree.getChildCount() == 0) {
//           System.out.println(tree.getText());
//       }else {
//           System.out.println("{");
//           level++;
//           for (int i = 0; i < tree.getChildCount(); i++) {
//               visit(tree.getChild(i));
//           }
//           level--;
//           System.out.println(indent + "}");
//
//       }
//        return null;
//    }
    private boolean isIdentifier(String text) {
        return text.matches("[a-zA-Z_][a-zA-Z0-9_]*");  // Example: check for valid variable names
    }

}