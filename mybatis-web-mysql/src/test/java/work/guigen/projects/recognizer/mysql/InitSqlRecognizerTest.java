package work.guigen.projects.recognizer.mysql;

import work.guigen.projects.config.mysql.InitSqlProperties;
import work.guigen.projects.entity.ExampleA;

public class InitSqlRecognizerTest {
    public static void main(String[] args) {
        Class<?> clazz = ExampleA.class;
        InitSqlRecognizer initSqlRecognizer = new InitSqlRecognizer();
        initSqlRecognizer.setModule("mybatis-web-mysql");
        initSqlRecognizer.setInitSqlProperties(
                InitSqlProperties.builder()
                        .createExecuteCmd(true)
                        .databaseName("daodejing")
                        .username("root")
                        .passwd("12345678")
                        .build()
        );

        initSqlRecognizer.createInitSql(clazz);
    }
}
