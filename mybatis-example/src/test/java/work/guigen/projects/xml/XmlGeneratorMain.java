package work.guigen.projects.xml;

import work.guigen.projects.entity.ExampleAbc;
import work.guigen.projects.xml.recognizer.mybatis.XmlRecognizer;

public class XmlGeneratorMain {
    /**
     * 根据class生成对应的mapper文件
     */
    public static void main(String[] args) {
        String module = "mybatis-example";
        // 需要添加
        new XmlRecognizer().createMapperFileByDefaultPath(ExampleAbc.class, module);
    }

}
