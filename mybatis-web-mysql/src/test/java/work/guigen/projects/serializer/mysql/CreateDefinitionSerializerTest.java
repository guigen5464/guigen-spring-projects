package work.guigen.projects.serializer.mysql;

import org.junit.jupiter.api.Test;
import work.guigen.projects.dtd.mysql.ColumnDefinition;
import work.guigen.projects.dtd.mysql.CreateDefinition;

public class CreateDefinitionSerializerTest {
    @Test
    public void test() {
        CreateDefinition value = new CreateDefinition();

        ColumnDefinition column = new ColumnDefinition();
        column.setDataType("varchar(255)");
        column.setNotNull(true);
        column.setPrimaryKey(true);
        column.setAutoIncrement(true);

        value.setColumnDefinition(column);
        value.setColName("name");

        System.out.println(value.serialize());
    }

}
