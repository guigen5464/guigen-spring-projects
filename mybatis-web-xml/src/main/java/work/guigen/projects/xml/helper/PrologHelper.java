package work.guigen.projects.xml.helper;

import work.guigen.projects.xml.dtd.Prolog;

public class PrologHelper {
    public Prolog createDefaultProlog() {
        return new Prolog("1.0", "UTF-8");
    }

}
