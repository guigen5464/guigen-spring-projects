package work.guigen.projects.xml;

import work.guigen.projects.xml.dtd.CharData;
import work.guigen.projects.xml.generator.SerializerCodeGenerator;

public class SerializerCodeGeneratorMain {

    public static void main(String[] args) {
        // param to modify
        Class<?> clazz = CharData.class;
        new SerializerCodeGenerator().generateSerializerCode(clazz);
    }

}
