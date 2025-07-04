package work.guigen.projects.xml.helper.mybatis;

import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.xml.dtd.*;
import work.guigen.projects.xml.enumeration.ExternalIDType;

public class MybatisXmlDocumentHelper {
    public XmlDocument recognize(Class<?> clazz) {
        XmlDocument xmlDocument = new XmlDocument();
        xmlDocument.setProlog(getDefaultProlog());
        xmlDocument.setElement(new MapperElemHelper().recognize(clazz));
        return xmlDocument;
    }

    public Prolog getDefaultProlog() {
        Prolog prolog = new Prolog();
        prolog.setXmlDecl(getDefaultXmlDecl());
        prolog.setDocTypeDecl(getDefaultDocTypeDecl());
        return prolog;
    }

    public XmlDecl getDefaultXmlDecl() {
        return new XmlDecl(getVersion(), getEncoding());
    }

    public DocTypeDecl getDefaultDocTypeDecl() {
        DocTypeDecl value = new DocTypeDecl();
        value.setName("mapper");
        value.setExternalID(getDefaultExternalID());
        return value;
    }

    public ExternalID getDefaultExternalID() {
        ExternalID value = new ExternalID();
        value.setExternalIDType(ExternalIDType.PUBLIC);
        value.setPubIdLiteral("-//mybatis.org//DTD Mapper 3.0//EN");
        value.setSystemLiteral("http://mybatis.org/dtd/mybatis-3-mapper.dtd");
        return value;
    }


    @Getter
    @Setter
    private String version = "1.0";
    @Getter
    @Setter
    private String encoding = "UTF-8";

}
