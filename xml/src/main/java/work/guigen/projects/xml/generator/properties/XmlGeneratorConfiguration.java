package work.guigen.projects.xml.generator.properties;

import lombok.Getter;
import lombok.Setter;

public class XmlGeneratorConfiguration {
    @Setter
    @Getter
    private XmlGeneratorProperties xmlGeneratorProperties;

    public XmlGeneratorProperties generatorProperties() {
        if (xmlGeneratorProperties == null) {
            return defaultGeneratorProperties();
        }
        return xmlGeneratorProperties;
    }

    public XmlGeneratorProperties defaultGeneratorProperties() {
        XmlGeneratorProperties properties = new XmlGeneratorProperties();
        properties.setModule("mybatis-web-xml");
        properties.setPathSplitter("\\");
        return properties;
    }

}
