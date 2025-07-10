package work.guigen.projects;

import work.guigen.io.code.SerializerCodeGenerator;
import work.guigen.projects.dtd.mysql.CreateDefinition;

public class MysqlSerializerCodeGenerator {
    public static void main(String[] args) {
        Class<?> clazz = CreateDefinition.class;

        new SerializerCodeGenerator().generateSerializerCode(clazz);
    }

}
