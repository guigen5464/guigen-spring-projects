package work.guigen.projects.xml.helper;

import work.guigen.projects.xml.dtd.ExternalID;
import work.guigen.projects.xml.enumeration.ExternalIDType;

public class ExternalIDHelper {
    // TODO 这个是mybatis的默认方法，不应该成为所有的默认方法
    public ExternalID createDefault() {
        ExternalID value = new ExternalID();
        value.setExternalIDType(ExternalIDType.PUBLIC);
        value.setPubIdLiteral("-//mybatis.org//DTD Mapper 3.0//EN");
        value.setSystemLiteral("http://mybatis.org/dtd/mybatis-3-mapper.dtd");
        return value;
    }

}
