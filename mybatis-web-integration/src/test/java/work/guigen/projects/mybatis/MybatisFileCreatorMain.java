package work.guigen.projects.mybatis;

import work.guigen.projects.mybatis.demo.Demo;

public class MybatisFileCreatorMain {

    public static void main(String[] args) {
        Class<?> clazz = Demo.class;

        MybatisFileCreator creator = new MybatisFileCreator();
        creator.setCodeRoot("src\\test\\java");
        creator.setMapperRoot("src\\test\\resources\\mapper");
        creator.setSqlRoot("src\\test\\resources\\sql-init");
        creator.createAllWebFiles(clazz);
    }

}
