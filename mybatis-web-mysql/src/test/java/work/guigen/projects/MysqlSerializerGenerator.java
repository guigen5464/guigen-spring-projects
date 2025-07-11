package work.guigen.projects;

import work.guigen.io.code.GeneratorHelper;
import work.guigen.io.code.SerializerGenerator;
import work.guigen.projects.dtd.mysql.*;
import work.guigen.projects.generator.MysqlGeneratorConfiguration;

public class MysqlSerializerGenerator {

    public static void main(String[] args) {
        Class<?> clazz = CreateTable.class;

        GeneratorHelper.setGeneratorConfiguration(new MysqlGeneratorConfiguration());
        new SerializerGenerator("dtd").generateClass(clazz);
    }


}
