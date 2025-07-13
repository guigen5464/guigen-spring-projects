package work.guigen.projects.java.recognizer.mybatis;

import work.guigen.projects.demo.entity.ExampleC;

public class ServiceImplRecognizerMain {
    public static void main(String[] args) {
        Class<?> clazz = ExampleC.class;
        new ServiceImplRecognizer().createFile(clazz, "mybatis-web-java-simple", "src/test/java");
    }

}
