package work.guigen.projects;

import work.guigen.io.code.SerializerCodeGenerator;
import work.guigen.projects.dtd.mysql.*;

public class MysqlSerializerCodeGenerator {
    public static void main(String[] args) {
        Class<?> clazz = CreateTable.class;

        new SerializerCodeGenerator().generateSerializerCode(clazz);
    }

}
