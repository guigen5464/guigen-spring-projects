package work.guigen.projects.generator;

import work.guigen.io.code.GeneratorConfiguration;
import work.guigen.io.code.GeneratorProperties;

public class MysqlGeneratorConfiguration extends GeneratorConfiguration {
    @Override
    public GeneratorProperties defaultGeneratorProperties() {
        GeneratorProperties properties = super.defaultGeneratorProperties();
        properties.setModule("mybatis-web-mysql");
        return properties;
    }

}
