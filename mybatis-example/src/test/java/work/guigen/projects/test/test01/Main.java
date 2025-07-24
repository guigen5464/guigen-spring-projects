package work.guigen.projects.test.test01;

import work.guigen.projects.recognizer.mysql.CreateTableSqlRecognizer;

public class Main {
    public static void main(String[] args) {
        System.out.println(new CreateTableSqlRecognizer().recognize(ExampleE.class).serialize());
    }

}
