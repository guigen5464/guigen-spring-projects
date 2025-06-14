package work.guigen.projects.xml.helper;

import work.guigen.projects.xml.dtd.XmlDecl;

public class XmlDeclHelper {
    public XmlDecl createDefault() {
        return new XmlDecl("1.0", "UTF-8");
    }

}
