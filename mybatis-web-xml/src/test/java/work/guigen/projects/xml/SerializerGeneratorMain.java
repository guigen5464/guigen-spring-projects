package work.guigen.projects.xml;

import work.guigen.projects.xml.dtd.XmlDocument;
import work.guigen.projects.xml.generator.SerializerGenerator;

public class SerializerGeneratorMain {
    public static void main(String[] args) {
        Class<?> clazz = XmlDocument.class;
        new SerializerGenerator().generateClass(clazz);
    }

}
