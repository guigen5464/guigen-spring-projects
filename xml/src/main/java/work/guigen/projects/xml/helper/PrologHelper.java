package work.guigen.projects.xml.helper;

import work.guigen.projects.xml.dtd.Prolog;

public class PrologHelper {
    public Prolog createDefault() {
        Prolog value = new Prolog();
        value.setXmlDecl(new XmlDeclHelper().createDefault());
        return value;
    }

}
