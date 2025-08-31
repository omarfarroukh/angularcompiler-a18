package CodeGeneration;

import AST.*;
import org.apache.commons.io.FileUtils;


import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class Generator {
    public void generate(App app) {
        String Space = "\t\t";

//        File source = new File("Result\\style.css");
//        File dest = new File("Result\\generate.css");
//        try {
//            FileUtils.copyFile(source, dest);
//            System.out.println("File copied successfully.");
//        } catch (IOException e) {
//            System.err.println("An error occurred: " + e.getMessage());
//        }

        try {
            FileWriter fw = new FileWriter("C:\\\\Users\\\\Yasser\\\\Documents\\\\NetBeansProjects\\\\compiler_project\\\\src\\\\Result\\\\GeneratedCode.html");
            generate("<!DOCTYPE html>", fw);
            generate("\n<html lang=\"en\">", fw);
            generate("\n<head>", fw);
            generate("\n    <meta charset=\"UTF-8\">", fw);
            generate("\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">", fw);
            generate("\n    <title>Product List with Details</title>", fw);
            generate("\n    <style>", fw);
            generate("\n        * {", fw);
            generate("\n            margin: 0;", fw);
            generate("\n            padding: 0;", fw);
            generate("\n            box-sizing: border-box;", fw);
            generate("\n            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        body {", fw);
            generate("\n            background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);", fw);
            generate("\n            min-height: 100vh;", fw);
            generate("\n            padding: 20px;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .container {", fw);
            generate("\n            max-width: 1200px;", fw);
            generate("\n            margin: 0 auto;", fw);
            generate("\n            padding: 20px;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        header {", fw);
            generate("\n            text-align: center;", fw);
            generate("\n            margin-bottom: 30px;", fw);
            generate("\n            padding: 20px;", fw);
            generate("\n            background: white;", fw);
            generate("\n            border-radius: 10px;", fw);
            generate("\n            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        h1 {", fw);
            generate("\n            color: #2c3e50;", fw);
            generate("\n            margin-bottom: 10px;", fw);
            generate("\n            font-size: 2.5rem;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .subtitle {", fw);
            generate("\n            color: #7f8c8d;", fw);
            generate("\n            font-size: 1.2rem;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .content {", fw);
            generate("\n            display: flex;", fw);
            generate("\n            gap: 30px;", fw);
            generate("\n            flex-wrap: wrap;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-list {", fw);
            generate("\n            flex: 1;", fw);
            generate("\n            min-width: 300px;", fw);
            generate("\n            background: white;", fw);
            generate("\n            border-radius: 10px;", fw);
            generate("\n            padding: 20px;", fw);
            generate("\n            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-list h2 {", fw);
            generate("\n            color: #2c3e50;", fw);
            generate("\n            margin-bottom: 20px;", fw);
            generate("\n            padding-bottom: 10px;", fw);
            generate("\n            border-bottom: 2px solid #ecf0f1;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-item {", fw);
            generate("\n            display: flex;", fw);
            generate("\n            align-items: center;", fw);
            generate("\n            padding: 15px;", fw);
            generate("\n            border-radius: 8px;", fw);
            generate("\n            margin-bottom: 15px;", fw);
            generate("\n            cursor: pointer;", fw);
            generate("\n            transition: all 0.3s ease;", fw);
            generate("\n            border: 1px solid #ecf0f1;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-item:hover {", fw);
            generate("\n            transform: translateY(-3px);", fw);
            generate("\n            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);", fw);
            generate("\n            border-color: #3498db;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-item.active {", fw);
            generate("\n            background-color: #e1f5fe;", fw);
            generate("\n            border-color: #039be5;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-image {", fw);
            generate("\n            width: 60px;", fw);
            generate("\n            height: 60px;", fw);
            generate("\n            border-radius: 10px;", fw);
            generate("\n            overflow: hidden;", fw);
            generate("\n            margin-right: 15px;", fw);
            generate("\n            background-color: #f1f1f1;", fw);
            generate("\n            display: flex;", fw);
            generate("\n            align-items: center;", fw);
            generate("\n            justify-content: center;", fw);
            generate("\n            font-weight: bold;", fw);
            generate("\n            color: #7f8c8d;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-info {", fw);
            generate("\n            flex-grow: 1;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-name {", fw);
            generate("\n            font-weight: 600;", fw);
            generate("\n            color: #2c3e50;", fw);
            generate("\n            margin-bottom: 5px;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-price {", fw);
            generate("\n            color: #e74c3c;", fw);
            generate("\n            font-weight: bold;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-detail {", fw);
            generate("\n            flex: 2;", fw);
            generate("\n            min-width: 300px;", fw);
            generate("\n            background: white;", fw);
            generate("\n            border-radius: 10px;", fw);
            generate("\n            padding: 25px;", fw);
            generate("\n            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);", fw);
            generate("\n            display: flex;", fw);
            generate("\n            flex-direction: column;", fw);
            generate("\n            align-items: center;", fw);
            generate("\n            text-align: center;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .product-detail h2 {", fw);
            generate("\n            color: #2c3e50;", fw);
            generate("\n            margin-bottom: 20px;", fw);
            generate("\n            padding-bottom: 10px;", fw);
            generate("\n            border-bottom: 2px solid #ecf0f1;", fw);
            generate("\n            width: 100%;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .detail-image {", fw);
            generate("\n            width: 200px;", fw);
            generate("\n            height: 200px;", fw);
            generate("\n            border-radius: 10px;", fw);
            generate("\n            margin-bottom: 20px;", fw);
            generate("\n            background-color: #f1f1f1;", fw);
            generate("\n            display: flex;", fw);
            generate("\n            align-items: center;", fw);
            generate("\n            justify-content: center;", fw);
            generate("\n            font-weight: bold;", fw);
            generate("\n            font-size: 1.5rem;", fw);
            generate("\n            color: #7f8c8d;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .detail-name {", fw);
            generate("\n            font-size: 1.8rem;", fw);
            generate("\n            color: #2c3e50;", fw);
            generate("\n            margin-bottom: 10px;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .detail-price {", fw);
            generate("\n            font-size: 1.5rem;", fw);
            generate("\n            color: #e74c3c;", fw);
            generate("\n            font-weight: bold;", fw);
            generate("\n            margin-bottom: 20px;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .detail-id {", fw);
            generate("\n            color: #7f8c8d;", fw);
            generate("\n            font-size: 1rem;", fw);
            generate("\n            margin-bottom: 20px;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        .no-selection {", fw);
            generate("\n            color: #7f8c8d;", fw);
            generate("\n            font-style: italic;", fw);
            generate("\n            text-align: center;", fw);
            generate("\n            padding: 40px 0;", fw);
            generate("\n        }", fw);
            generate("\n", fw);
            generate("\n        @media (max-width: 768px) {", fw);
            generate("\n            .content {", fw);
            generate("\n                flex-direction: column;", fw);
            generate("\n            }", fw);
            generate("\n", fw);
            generate("\n            .product-list, .product-detail {", fw);
            generate("\n                width: 100%;", fw);
            generate("\n            }", fw);
            generate("\n        }", fw);
            generate("\n    </style>", fw);
            generate("\n</head>", fw);
            generate("\n<body>", fw);
            generate("\n<div class=\"container\">", fw);
            generate("\n    <header>", fw);
            generate("\n        <h1>Product Catalog</h1>", fw);
            generate("\n        <p class=\"subtitle\">Click on a product to view details</p>", fw);
            generate("\n    </header>", fw);
            generate("\n", fw);
            generate("\n    <div class=\"content\">", fw);
            generate("\n        <div class=\"product-list\">", fw);
            generate("\n            <h2>Products</h2>", fw);
            generate("\n            <div id=\"product-list-container\">", fw);
            generate("\n                <!-- Product list will be generated here -->", fw);
            generate("\n            </div>", fw);
            generate("\n        </div>", fw);
            generate("\n", fw);
            generate("\n        <div class=\"product-detail\">", fw);
            generate("\n            <h2>Product Details</h2>", fw);
            generate("\n            <div id=\"product-detail-container\">", fw);
            generate("\n                <div class=\"no-selection\">Please select a product to view details</div>", fw);
            generate("\n            </div>", fw);
            generate("\n        </div>", fw);
            generate("\n    </div>", fw);
            generate("\n</div>", fw);
            generate("\n<script>\n", fw);
            if (app.getExports() != null) {
                generateExport(app.getExports().get(0), Space, fw);
            }
            generate("\n",fw);
            generate("\n</script>", fw);
            generate("\n</body>", fw);
            generate("\n</html>", fw);
            fw.flush();
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void generate(String s, FileWriter fw) {
        try {
            System.out.print("\n");
            fw.append(s);
        } catch (IOException e) {
            System.out.println("error" + e.getMessage());
        }
    }

    private void generateExport(Exports exports, String s, FileWriter fw) {
        if (exports.getClassBody() != null) {
//            generateClassBody(exports.getClassBody(),fw);
            //products
            String functionName = exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getId();
            //div
            String htmlTagName = exports.getDecorators().get(0).getComponentConfig().getTemplate().getHtmlBody().getHtml1().getHtmlOpen().getSyntax();
            //product
            String parameter = exports.getClassBody().getFunctions().get(0).getFunctionBody().getThisCalls().get(0).getIds().get(0);
            //id
            String property = exports.getClassBody().getFunctions().get(1).functionBody.getReturnStatement().getLiteChain().getFunctionCall().getArrowFunction().getThisCall().getIds().get(1);
            if (exports.getClassBody().getFunctions().get(1) != null) {
//            generateFunction(classBody.getFunctions().get(1),fw);
                generate("const " + functionName + " = [\n", fw);
                generate("{ " + exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(0).getKey() + ": " + exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(0).getValue().getIntegerValue() + ", ", fw);
                generate(exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(1).getKey() + ": " + exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(1).getValue().getStringValue() + ", ", fw);
                generate(exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(2).getKey() + ": " + exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(2).getValue().getIntegerValue() + ", ", fw);
                generate(exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(3).getKey() + ": " + exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(3).getValue().getStringValue() + "}, \n", fw);
                generate("];", fw);
                generate("        function renderProductList() {\n", fw);
                generate("            const container = document.getElementById('product-list-container');\n", fw);
                generate("            container.innerHTML = '';\n", fw);
                //TODO: [] problem
                generate("            " + functionName + ".forEach(" + parameter + " => {\n", fw);
                generate("                const " + parameter + "Element = document.createElement('"+htmlTagName+"');\n", fw);
                generate("                "+parameter+"Element.className = '"+parameter+"-item';\n",fw);
                generate("                "+parameter+"Element.dataset."+property+" = "+parameter+"."+property+";\n",fw);
                generate("                "+parameter+"Element.innerHTML = `\n",fw);
                //TODO: image
                generate("                    <"+htmlTagName+" class=\"'"+parameter+"'-"+exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(3).getKey()+"\">${"+parameter+"."+property+"}</"+htmlTagName+">\n",fw);
                generate("                    <"+htmlTagName+" class=\""+parameter+"-info\">\n",fw);
                //TODO: name
                generate("                        <"+htmlTagName+" class=\""+parameter+"-name\">${product."+exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(1).getKey()+"}</div>\n",fw);
                //TODO: price
                generate("                        <"+htmlTagName+" class=\""+parameter+"-"+exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(2).getKey()+"\">$${"+parameter+"."+exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(2).getKey()+"}</"+htmlTagName+">\n",fw);
                generate("                    </"+htmlTagName+">\n",fw);
                generate("                `;\n",fw);
                generate("                "+parameter+"Element.addEventListener('click', () => {\n",fw);
                generate("                    document.querySelectorAll('."+parameter+"-item').forEach(item => {\n",fw);
                generate("                        item.classList.remove('active');\n",fw);
                generate("                    });\n",fw);
                generate("                    "+parameter+"Element.classList.add('active');\n",fw);
                generate("                    showProductDetail("+parameter+"."+property+");\n",fw);
                generate("                });\n",fw);
                generate("                container.appendChild("+parameter+"Element);\n",fw);
                generate("            });\n",fw);
                generate("        }\n",fw);
                //TODO: productId
                generate("        function showProductDetail(productId) {\n",fw);
                //TODO: Implement if productDetailsComponent
                generate("            const container = document.getElementById('product-detail-container');\n",fw);
                generate("            const "+parameter+" = "+functionName+".find(p => p."+property+" === productId);\n",fw);
                generate("            if ("+parameter+") {\n",fw);
                generate("                container.innerHTML = `\n",fw);
                generate("                    <"+htmlTagName+" class=\"detail-image\">${"+parameter+"."+property+"}</"+htmlTagName+">\n",fw);
                generate("                    <h3 class=\"detail-name\">${"+parameter+"."+exports.getClassBody().getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(1).getKey()+"}</h3>\n",fw);
                generate("                    <div class=\"detail-price\">$${product.price}</div>\n",fw);
                generate("                    <div class=\"detail-id\">Product ID: ${product.id}</div>\n",fw);
                generate("                    <p>This is a detailed description of the ${product.name}. It's an excellent product with many great features that customers love.</p>\n",fw);
                generate("                    <p>Lorem ipsum dolor sit amet, consectetur adipiscing elit. Nullam eget felis eget urna ultrices ultricies.</p>\n",fw);
                generate("                `;\n",fw);
                generate("            } else {\n",fw);
                generate("                container.innerHTML = '<"+htmlTagName+" class=\"no-selection\">Product not found</div>';\n",fw);
                generate("            }\n",fw);
                generate("         }\n",fw);
                generate("        document.addEventListener('DOMContentLoaded', () => {\n",fw);
                generate("            renderProductList();\n",fw);
                generate("        });\n",fw);
            }
        }
    }
    private void generateClassBody(classBody classBody,FileWriter fw){
        String functionName =classBody.getFunctions().get(1).getFunctionBody().getVariables().get(0).getId();

        if (classBody.getFunctions().get(1) != null) {
//            generateFunction(classBody.getFunctions().get(1),fw);
            generate("const "+functionName+" = [\n",fw);
            generate("{ "+classBody.getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(0).getKey()+": "+classBody.getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(0).getValue().getIntegerValue()+", ",fw);
            generate(classBody.getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(1).getKey()+": "+classBody.getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(1).getValue().getStringValue()+", ",fw);
            generate(classBody.getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(2).getKey()+": "+classBody.getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(2).getValue().getIntegerValue()+", ",fw);
            generate(classBody.getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(3).getKey()+": "+classBody.getFunctions().get(1).getFunctionBody().getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(3).getValue().getStringValue()+"}, \n",fw);
            generate("];",fw);
            generate("        function renderProductList() {\n",fw);
            generate("            const container = document.getElementById('product-list-container');\n",fw);
            generate("            container.innerHTML = '';\n",fw);
            //TODO: [] problem
            generate("            "+functionName+".forEach("+classBody.getFunctions().get(0).getFunctionBody().getThisCalls().get(0).getIds()+" => {\n",fw);
            generate("                const "+classBody.getFunctions().get(0).getFunctionBody().getThisCalls().get(0).getIds()+"Element = document.createElement('div');\n",fw);


        }
    }
    private void generateFunction(function function,FileWriter fw){
        if (function.getFunctionBody()!=null){
            generateFunctionBody(function.getFunctionBody(),fw);
        }
    }
    private void generateFunctionBody(functionBody functionBody, FileWriter fw){
        String functionName =functionBody.getVariables().get(0).getId();
        if (functionBody.getVariables() != null) {
//            generateVariable(functionBody.getVariables().get(0),fw);
            generate("const "+functionName+" = [\n",fw);
            generate("{ "+functionBody.getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(0).getKey()+": "+functionBody.getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(0).getValue().getIntegerValue()+", ",fw);
            generate(functionBody.getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(1).getKey()+": "+functionBody.getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(1).getValue().getStringValue()+", ",fw);
            generate(functionBody.getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(2).getKey()+": "+functionBody.getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(2).getValue().getIntegerValue()+", ",fw);
            generate(functionBody.getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(3).getKey()+": "+functionBody.getVariables().get(0).getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(3).getValue().getStringValue()+"}, \n",fw);
            generate("];",fw);
            generate("        function renderProductList() {\n",fw);
            generate("            const container = document.getElementById('product-list-container');\n",fw);
            generate("            container.innerHTML = '';\n",fw);
            generate("            "+functionName+".forEach(product => {\n",fw);
        }
    }
    private void generateVariable(Variable variable,FileWriter fw){
        if (variable.getId() != null) {
//            generate("const "+variable.getId()+" = [\n",fw);
//            generate("{ "+variable.getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(0).getKey()+": "+variable.getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(0).getValue().getIntegerValue()+", ",fw);
//            generate(variable.getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(1).getKey()+": "+variable.getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(1).getValue().getStringValue()+", ",fw);
//            generate(variable.getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(2).getKey()+": "+variable.getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(2).getValue().getIntegerValue()+", ",fw);
//            generate(variable.getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(3).getKey()+": "+variable.getValue().getArray().getSubValues().get(0).getObjectInArray().get(0).getProperties().get(3).getValue().getStringValue()+"}, \n",fw);
//            generate("];",fw);
        }
    }
    private void generateValue(VariableValue value,FileWriter fw){
        if (value.getArray() != null) {
            generateArray(value.getArray(),fw);
        }
    }
    private void generateArray(Array array,FileWriter fw){
        if (array.getSubValues().get(0) != null) {
            generateSubValue(array.getSubValues().get(0),fw);
        }
    }
    private void generateSubValue(SubValue subValue,FileWriter fw){
        if (subValue.getObjectInArray().get(0) != null) {
            generateObjectInArray(subValue.getObjectInArray().get(0),fw);
        }
    }
    private void generateObjectInArray(ObjectInArray objectInArray,FileWriter fw){
        for (int i=0;i >= objectInArray.getProperties().size();i++)
        if (objectInArray.getProperties() !=null){
        }
    }
}
