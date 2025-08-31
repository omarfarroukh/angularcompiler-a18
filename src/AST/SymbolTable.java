package AST;

import java.util.*;
import java.util.Map;

public class SymbolTable {
    private final Deque<Map<String, Row>> scopeStack = new ArrayDeque<>();
    private  Map<String, Row> PrintMap = new LinkedHashMap<>();

    public Map<String, Row> getPrintMap() {
        return PrintMap;
    }

    public SymbolTable() {
        enterScope(); // Start with global scope
    }

    // Enters a new scope
    public void enterScope() {
        scopeStack.push(new HashMap<>());
    }

    // Exits the current scope
    public void exitScope() {
        if (scopeStack.size() <= 1) {
            throw new IllegalStateException("Cannot exit the global scope");
        }
        scopeStack.pop();
    }

    // Adds a symbol to the current scope (now allows duplicate classes)
    public void add(String name, String type, String value ) {
        if (type == null || value == null || name == null ||
                type.isEmpty() || value.isEmpty() || name.isEmpty()) {
            throw new IllegalArgumentException("Name, type and value cannot be null or empty.");
        }

        Map<String, Row> currentScope = scopeStack.peek();
        String originalName = name;

//        if (currentScope.containsKey(name)) {
//            if ("class".equalsIgnoreCase(type)) {
//                // Allow duplicate class by storing under unique key
//                name = name + "#dup#" + UUID.randomUUID();
//                System.out.println("Duplicate class detected: " + originalName);
//            } else {
//                System.out.println("Duplicate entry in current scope: name = " + name);
//                return;
//            }
//        }

        Row row = new Row();
        row.setName(originalName); // Keep logical name for semantic check
        row.setType(type);
        row.setValue(value);
        row.setScope_level(scopeStack.size());

        PrintMap.put(name, row); // use unique name for printing
        currentScope.put(name, row);
    }

    public void add(String name, String type, String value ,String RelatedError) {
        if (type == null || value == null || name == null ||
                type.isEmpty() || value.isEmpty() || name.isEmpty()) {
            throw new IllegalArgumentException("Name, type and value cannot be null or empty.");
        }

        Map<String, Row> currentScope = scopeStack.peek();
        String originalName = name;

//        if (currentScope.containsKey(name)) {
//            if ("class".equalsIgnoreCase(type)) {
//                // Allow duplicate class by storing under unique key
//                name = name + "#dup#" + UUID.randomUUID();
//                System.out.println("Duplicate class detected: " + originalName);
//            } else {
//                System.out.println("Duplicate entry in current scope: name = " + name);
//                return;
//            }
//        }

        Row row = new Row();
        row.setName(originalName); // Keep logical name for semantic check
        row.setType(type);
        row.setValue(value);
        row.setRelatedError(RelatedError);
        row.setScope_level(scopeStack.size());

        PrintMap.put(name, row); // use unique name for printing
        currentScope.put(name, row);
    }




    // Looks up a symbol in all scopes (first match)
    public Row lookup(String name) {
        for (Map<String, Row> scope : scopeStack) {
            if (scope.containsKey(name)) {
                return scope.get(name);
            }
        }
        return null;
    }

    // Looks up in current scope only
    public Row lookupCurrentScope(String name) {
        return scopeStack.peek().get(name);
    }

    // Gets all rows for semantic analysis
    public List<Row> getAllRows() {
        List<Row> allRows = new ArrayList<>();
        for (Map<String, Row> scope : scopeStack) {
            allRows.addAll(scope.values());
        }
        return allRows;
    }

    // Print the entire symbol table with scope info
    public void print() {
        if (scopeStack.isEmpty()) {
            System.out.println("Symbol table is empty.");
            return;
        }

        int nameWidth = 20;
        int valueWidth = 30;
        int typeWidth = 20;
        int scopeWidth = 10;

        String format = "| %-20s | %-30s | %-20s | %-10s |\n";
        String separator = "+----------------------+--------------------------------+----------------------+------------+\n";
        String headerFormat = "| %-20s | %-30s | %-20s | %-10s |\n";




        System.out.print(separator);
        System.out.printf(headerFormat, "Symbol Name", "Symbol Value", "Symbol Type", "Scope Level");
        System.out.print(separator);

        for (Row row : PrintMap.values()) {
            String name = clean(row.getName(), nameWidth);
            String value = clean(row.getValue(), valueWidth);
            String type = clean(row.getType(), typeWidth);
            String scope = String.valueOf(row.getScope_level());

            List<String> nameLines = splitToLines(name, nameWidth);
            List<String> valueLines = splitToLines(value, valueWidth);
            List<String> typeLines = splitToLines(type, typeWidth);
            List<String> scopeLines = splitToLines(scope, scopeWidth);

            int maxLines = Collections.max(Arrays.asList(
                    nameLines.size(), valueLines.size(), typeLines.size(), scopeLines.size()
            ));

            for (int i = 0; i < maxLines; i++) {
                String namePart = i < nameLines.size() ? nameLines.get(i) : "";
                String valuePart = i < valueLines.size() ? valueLines.get(i) : "";
                String typePart = i < typeLines.size() ? typeLines.get(i) : "";
                String scopePart = i < scopeLines.size() ? scopeLines.get(i) : "";

                System.out.printf(format, namePart, valuePart, typePart, scopePart);
            }
        }

        System.out.print(separator);
    }

    public static List<String> splitToLines(String text, int width) {
        List<String> lines = new ArrayList<>();
        for (int i = 0; i < text.length(); i += width) {
            lines.add(text.substring(i, Math.min(i + width, text.length())));
        }
        return lines;
    }

    private static String clean(String input, int maxWidth) {
        if (input == null) return "null";
        return input.replaceAll("\n", " ").replaceAll("\\s+", " ").trim();
    }

    public  Row lookAt(String type){
        for (Row row : PrintMap.values()) {
            if(Objects.equals(row.getType(), type)) {
                {
                    return row;
                }
            }
        }
        return new Row();
    }


    public  Row lookAtByName(String name){
        for (Row row : PrintMap.values()) {
            if(Objects.equals(row.getName(), name)) {
                {
                    return row;
                }
            }
        }
        return new Row();
    }

    public  List<Row> lookAtByNameList(String name){
        List<Row>rows= new ArrayList<>();
        for (Row row : PrintMap.values()) {
            if(Objects.equals(row.getName(), name)) {
                {
                    rows.add(row);
                }
            }
        }
        return rows;
    }



    public boolean IsExist(String type){
        boolean IsExist=false;
        for (Row row : PrintMap.values()) {
            if(Objects.equals(row.getType(), type)) {
                {
                    IsExist = true;
                    break;
                }
            }
        }

        return IsExist;
    }
}



//    public void print() {
//        if (scopeStack.isEmpty()) {
//            System.out.println("Symbol table is empty.");
//            return;
//        }
//
//        // Formatting strings
//        String format = "| %-20s | %-30s | %-20s | %-10s |\n";
//        String separator = "+----------------------+--------------------------------+----------------------+------------+\n";
//        String headerFormat = "| %-20s | %-30s | %-20s | %-10s |\n";
//
//        System.out.print(separator);
//        System.out.printf(headerFormat, "Symbol Name", "Symbol Value", "Symbol Type", "Scope Level");
//        System.out.print(separator);
//
//        // Print from innermost to outermost scope (scope level decreases as we go down the stack)
//        int currentScopeLevel = scopeStack.size() - 1;
////        int currentScopeLevel = 3;
//
//        for (Map<String, Row> scope : scopeStack) {
//            for (Row row : scope.values()) {
//                System.out.printf(format,
//                        row.getName() != null ? row.getName() : "null",
//                        row.getValue() != null ? row.getValue() : "null",
//                        row.getType() != null ? row.getType() : "null",
//                        currentScopeLevel);
//            }
//            currentScopeLevel--;
//        }
//        System.out.print(separator);
//    }
