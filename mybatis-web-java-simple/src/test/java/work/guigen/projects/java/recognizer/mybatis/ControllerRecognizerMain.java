package work.guigen.projects.java.recognizer.mybatis;

import work.guigen.projects.demo.entity.ExampleC;

public class ControllerRecognizerMain {
    public static void main(String[] args) {
        Class<?> clazz = ExampleC.class;
        new ControllerRecognizer().createFile(clazz, "mybatis-web-java-simple", "src\\test\\java");
    }

}
