package work.guigen.projects.xml.helper;

import work.guigen.projects.xml.dtd.DocTypeDecl;

public class DocTypeDeclHelper {
    // TODO 这是mybatis的默认方法，不应该成为所有的默认方法
    public DocTypeDecl createDefault() {
        DocTypeDecl value = new DocTypeDecl();
        value.setName("mapper");
        value.setExternalID(new ExternalIDHelper().createDefault());
        return value;
    }

}
