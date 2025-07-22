package work.guigen.projects.xml;

import work.guigen.io.code.SerializerTestGenerator;
import work.guigen.projects.xml.dtd.mybatis.InsertElem;

public class SerializerTestGeneratorMain {
    public static void main(String[] args) {
        Class<?> clazz = InsertElem.class;
        SerializerTestGenerator serializerTestGenerator = new SerializerTestGenerator();
        serializerTestGenerator.getPackageHelper().setEntityPackageSection("dtd");

        serializerTestGenerator.createFile(clazz, "mybatis-web-xml", "src\\test\\java");
    }

}
