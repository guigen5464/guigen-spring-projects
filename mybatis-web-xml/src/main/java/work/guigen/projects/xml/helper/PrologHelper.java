package work.guigen.projects.xml.helper;

import work.guigen.projects.xml.dtd.Prolog;

public class PrologHelper {
    public Prolog createDefault() {
        Prolog prolog = new Prolog();
        prolog.setXmlDecl(new XmlDeclHelper().createDefault());
        return prolog;
    }

}
