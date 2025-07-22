package work.guigen.projects;

import work.guigen.io.code.SerializerGenerator;
import work.guigen.projects.dtd.mysql.CreateTable;

public class MysqlSerializerGenerator {

    public static void main(String[] args) {
        Class<?> clazz = CreateTable.class;

        SerializerGenerator serializerGenerator = new SerializerGenerator();
        serializerGenerator.getPackageHelper().setEntityPackageSection("dtd");

        serializerGenerator.createFile(clazz, "mybatis-web-mysql", "src/main/java");
    }


}
