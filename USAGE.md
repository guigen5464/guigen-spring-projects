# 

## 使用

pom文件中添加

    <dependencies>
        <dependency>
            <groupId>work.guigen.projects</groupId>
            <artifactId>mybatis-web-integration</artifactId>
            <version>1.0.2</version>
        </dependency>
    </dependencies>

生成代码


    public static void main(String[] args) {
        Class<?> clazz = ExampleD.class;
        String module = "mybatis-example";
        MybatisFileCreator mybatisFileCreator = new MybatisFileCreator(module);
        mybatisFileCreator.createAllWebFiles(clazz);
        // 或者根据需要单独生成需要的代码
        //        mybatisFileCreator.createAllWebFiles(clazz);
        //        mybatisFileCreator.createInitMysql(clazz);
        //        mybatisFileCreator.createJavaWebFile(clazz);
    }
