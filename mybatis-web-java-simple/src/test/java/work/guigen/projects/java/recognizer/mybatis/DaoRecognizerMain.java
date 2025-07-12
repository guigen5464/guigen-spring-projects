package work.guigen.projects.java.recognizer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.demo.entity.ExampleC;

public class DaoRecognizerMain {
    public static void main(String[] args) {
        // 这里本来打算考虑将codeRoot中，如果是"/"的话，自动转换为"\"。但是又涉及到多个平台，就暂时算了
        new DaoRecognizer().createFile(ExampleC.class, "mybatis-web-java-simple", "src\\test\\java");
    }

}
