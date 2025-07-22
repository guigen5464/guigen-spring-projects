package work.guigen.projects;

import work.guigen.io.code.GeneratorHelper;
import work.guigen.io.code.SerializerTestGenerator;
import work.guigen.projects.dtd.mysql.*;
import work.guigen.projects.generator.MysqlGeneratorConfiguration;

public class MysqlSerializerTestGenerator {
    public static void main(String[] args) {
        Class<?> clazz = CreateTable.class;

        GeneratorHelper.setGeneratorConfiguration(new MysqlGeneratorConfiguration());
        boolean createObjectByHelper = false;
        // fixme
//        new SerializerTestGenerator("dtd").generateClass(clazz, createObjectByHelper);
        new SerializerTestGenerator().generateClass(clazz, createObjectByHelper);
    }

}
