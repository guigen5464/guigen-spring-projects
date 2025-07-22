package work.guigen.projects;

import work.guigen.io.code.SerializerTestGenerator;
import work.guigen.projects.dtd.mysql.CreateTable;

public class MysqlSerializerTestGenerator {
    public static void main(String[] args) {
        Class<?> clazz = CreateTable.class;
        SerializerTestGenerator serializerTestGenerator = new SerializerTestGenerator();
        serializerTestGenerator.getPackageHelper().setEntityPackageSection("dtd");

        serializerTestGenerator.createFile(clazz, "mybatis-web-mysql", "src\\test\\java");
    }

}
