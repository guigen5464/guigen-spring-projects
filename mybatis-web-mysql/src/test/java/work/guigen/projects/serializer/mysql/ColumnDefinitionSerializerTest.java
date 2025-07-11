package work.guigen.projects.serializer.mysql;

import org.junit.jupiter.api.Test;
import work.guigen.projects.dtd.mysql.ColumnDefinition;

public class ColumnDefinitionSerializerTest {
    @Test
    public void test1() {
        ColumnDefinition value = new ColumnDefinition();
        value.setDataType("varchar(255)");
        value.setNotNull(true);
        value.setPrimaryKey(true);
        value.setAutoIncrement(true);
        System.out.println(value.serialize());
    }

    @Test
    public void test2() {
        ColumnDefinition value = new ColumnDefinition();
        value.setDataType("timestamp");
        value.setDefaultValue("now()");
        System.out.println(value.serialize());
    }

}
