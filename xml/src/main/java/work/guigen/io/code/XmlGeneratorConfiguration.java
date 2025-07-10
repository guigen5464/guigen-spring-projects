package work.guigen.io.code;

public class XmlGeneratorConfiguration extends GeneratorConfiguration {
    @Override
    public GeneratorProperties defaultGeneratorProperties() {
        GeneratorProperties properties = super.defaultGeneratorProperties();
        properties.setModule("mybatis-web-xml");
        return properties;
    }

}
