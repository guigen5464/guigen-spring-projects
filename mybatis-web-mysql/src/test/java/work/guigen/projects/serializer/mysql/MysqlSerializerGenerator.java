package work.guigen.projects.serializer.mysql;

import work.guigen.io.code.GeneratorHelper;
import work.guigen.io.code.SerializerGenerator;
import work.guigen.projects.dtd.mysql.CreateDefinition;
import work.guigen.projects.generator.MysqlGeneratorConfiguration;

public class MysqlSerializerGenerator {

    public static void main(String[] args) {
        GeneratorHelper.setGeneratorConfiguration(new MysqlGeneratorConfiguration());
        Class<?> clazz = CreateDefinition.class;
        new SerializerGenerator("dtd").generateClass(clazz);
    }


}
