package work.guigen.projects.mybatis;

import work.guigen.projects.mybatis.demo.entity.Demo;

public class MybatisFileCreatorMain {

    public static void main(String[] args) {
        MybatisFileCreator creator = new MybatisFileCreator();
        Class<?> clazz = Demo.class;
        creator.setModule("mybatis-web-integration");

        creator.setCodeRoot("src\\test\\java");
        creator.setMapperRoot("src\\test\\resources\\mapper");
        creator.setSqlRoot("src\\test\\resources\\sql-init");
        creator.createAllWebFiles(clazz);
    }

}
