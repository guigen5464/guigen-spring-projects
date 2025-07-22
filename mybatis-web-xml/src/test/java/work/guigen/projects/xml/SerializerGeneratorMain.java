package work.guigen.projects.xml;

import work.guigen.io.code.SerializerGenerator;
import work.guigen.projects.xml.dtd.XmlDocument;

public class SerializerGeneratorMain {
    public static void main(String[] args) {
        Class<?> clazz = XmlDocument.class;

        SerializerGenerator serializerGenerator = new SerializerGenerator();
        serializerGenerator.getPackageHelper().setEntityPackageSection("dtd");

        serializerGenerator.createFile(clazz, "mybatis-web-xml", "src\\main\\java");
    }

}
