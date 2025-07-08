package work.guigen.projects.xml;

import work.guigen.projects.xml.dtd.mybatis.IdElem;
import work.guigen.projects.xml.generator.HelperGenerator;

public class HelperGeneratorMain {
    public static void main(String[] args) {
        Class<?> clazz = IdElem.class;
        new HelperGenerator().generateClass(clazz);
    }

}
