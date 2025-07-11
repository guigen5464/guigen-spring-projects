package work.guigen.projects.serializer.mysql;

import org.junit.jupiter.api.Test;
import work.guigen.projects.dtd.mysql.ColumnDefinition;
import work.guigen.projects.dtd.mysql.CreateDefinition;
import work.guigen.projects.dtd.mysql.CreateTable;

import java.util.List;

public class CreateTableSerializerTest {
    @Test
    public void test() {

        ColumnDefinition column = new ColumnDefinition();
        column.setDataType("bigint");
        column.setNotNull(true);
        column.setPrimaryKey(true);
        column.setAutoIncrement(true);

        CreateDefinition definition = new CreateDefinition();
        definition.setColumnDefinition(column);
        definition.setColName("name");

        CreateTable value = new CreateTable();
        value.setCreateDefinitions(List.of(definition));
        value.setTblName("test");
        value.setIfNotExists(true);

        System.out.println(value.serialize());
    }

}
