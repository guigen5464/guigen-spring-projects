package work.guigen.projects.xml.dtd.mybatis.attribute;

import org.junit.jupiter.api.Test;

public class ColumnAttributeTest {
    @Test
    public void test() {
        ColumnAttribute columnAttribute = new ColumnAttribute("create_time");
        System.out.println(columnAttribute);
    }

}
