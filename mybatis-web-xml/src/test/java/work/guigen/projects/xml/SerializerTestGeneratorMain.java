package work.guigen.projects.xml;

import work.guigen.projects.xml.dtd.mybatis.InsertElem;
import work.guigen.io.code.SerializerTestGenerator;

public class SerializerTestGeneratorMain {
    public static void main(String[] args) {
        Class<?> clazz = InsertElem.class;
        boolean createObjectByHelper = false;
        new SerializerTestGenerator("dtd").generateClass(clazz, createObjectByHelper);
    }

}
