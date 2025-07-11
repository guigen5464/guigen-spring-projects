package work.guigen.projects.recognizer.mysql;

import org.junit.jupiter.api.Test;
import work.guigen.projects.dtd.mysql.CreateTable;
import work.guigen.projects.entity.ExampleA;

public class CreateTableSqlRecognizerTest {
    @Test
    public void testRecognize() {
        CreateTable createTable = new CreateTableSqlRecognizer().recognize(ExampleA.class);
        System.out.println(createTable.serialize());
    }

}
