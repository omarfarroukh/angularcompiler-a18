package AST;

import java.util.ArrayList;
import java.util.List;

public class HtmlOpen extends ASTNode{
    private String jsx_open,syntax,jsx_close;
    private List<htmlClass> htmlClasses = new ArrayList<>();
    private List<NgFor> ngForList = new ArrayList<>();
    private List<NgIf> ngIfList = new ArrayList<>();
    private List<Click> clickList = new ArrayList<>();
    private List<RouterLink> routerLinks;
    public String getJsx_open() {
        return jsx_open;
    }

    public List<RouterLink> getRouterLinks() {
        return routerLinks;
    }

    public void setRouterLinks(List<RouterLink> routerLinks) {
        this.routerLinks = routerLinks;
    }

    public void setJsx_open(String jsx_open) {
        this.jsx_open = jsx_open;
    }

    public String getSyntax() {
        return syntax;
    }

    public void setSyntax(String syntax) {
        this.syntax = syntax;
    }

    public String getJsx_close() {
        return jsx_close;
    }

    public void setJsx_close(String jsx_close) {
        this.jsx_close = jsx_close;
    }

    public HtmlOpen() {
        super("Html_Open");
    }



    public List<htmlClass> getHtmlClasses() {
        return htmlClasses;
    }

    public void setHtmlClasses(List<htmlClass> htmlClasses) {
        this.htmlClasses = htmlClasses;
    }

    public List<NgFor> getNgForList() {
        return ngForList;
    }

    public void setNgForList(List<NgFor> ngForList) {
        this.ngForList = ngForList;
    }

    public List<NgIf> getNgIfList() {
        return ngIfList;
    }

    public void setNgIfList(List<NgIf> ngIfList) {
        this.ngIfList = ngIfList;
    }

    public List<Click> getClickList() {
        return clickList;
    }

    public void setClickList(List<Click> clickList) {
        this.clickList = clickList;
    }

    public void addHtmlClass(htmlClass htmlClass) {
        htmlClasses.add(htmlClass);
    }

    public void addNgFor(NgFor ngFor) {
        ngForList.add(ngFor);
    }

    public void addNgIf(NgIf ngIf) {
        ngIfList.add(ngIf);
    }

    public void addClick(Click click) {
        clickList.add(click);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("HtmlOpen {\n");


        if (!ngForList.isEmpty()) {
            sb.append("  ngForList First Element='").append(ngForList.get(0)).append("',\n");
        }
        if (!ngIfList.isEmpty()) {
            sb.append("  ngIfList First Element='").append(ngIfList.get(0)).append("',\n");
        }
        if (!clickList.isEmpty()) {
            sb.append("  clickList First Element='").append(clickList.get(0)).append("',\n");
        }

        if (!htmlClasses.isEmpty()) {
            sb.append("  htmlClasses=").append(htmlClasses).append(",\n");
        }


        sb.append("}");

        return sb.toString();
    }

}
