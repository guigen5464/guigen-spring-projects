package work.guigen.projects.java.recognizer.mybatis;

import work.guigen.projects.demo.entity.ExampleC;

public class ServiceRecognizerMain {
    public static void main(String[] args) {
        Class<?> clazz = ExampleC.class;
        new ServiceRecognizer().createFile(clazz, "mybatis-web-java-simple", "src\\test\\java");
    }
}
