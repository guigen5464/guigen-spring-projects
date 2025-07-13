package work.guigen.projects;

import work.guigen.projects.entity.ExampleD;
import work.guigen.projects.mybatis.MybatisFileCreator;

public class CodeGeneratorMain {

    public static void main(String[] args) {
        Class<?> clazz = ExampleD.class;
        String module = "mybatis-example";
        MybatisFileCreator mybatisFileCreator = new MybatisFileCreator(module);
        mybatisFileCreator.createAllWebFiles(clazz);
    }

}
