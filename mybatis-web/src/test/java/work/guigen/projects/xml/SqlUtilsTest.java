package work.guigen.projects.xml;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.helper.SqlHelper;

public class SqlUtilsTest {
    @Test
    public void testAddTableBetweenLines() {
        System.out.println(new SqlHelper().addTableBetweenLines("""
                select *
                from ${tableName}"""));
        System.out.println();
        System.out.println(new SqlHelper().addTableBetweenLines("select * from ${tableName}"));
        System.out.println();
        System.out.println(new SqlHelper().addTableBetweenLines("""
                select *
                from ${tableName}
                <where>
                    id = #{id}
                </where>"""));
    }

}
