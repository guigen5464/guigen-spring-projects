package work.guigen.projects.xml.helper;

import work.guigen.projects.xml.dtd.DocTypeDecl;

public class DocTypeDeclHelper {
    public DocTypeDecl createDefault() {
        DocTypeDecl value = new DocTypeDecl();
        value.setName("mapper");
        value.setExternalID(new ExternalIDHelper().createDefault());
        return value;
    }

}
