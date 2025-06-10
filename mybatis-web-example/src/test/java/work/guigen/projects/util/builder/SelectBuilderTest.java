package work.guigen.projects.util.builder;

import com.thoughtworks.xstream.XStream;
import org.apache.commons.text.StringSubstitutor;
import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleAbc;
import work.guigen.projects.util.helper.MapperHelper;
import work.guigen.projects.util.helper.ResultMapHelper;
import work.guigen.projects.util.mapper.Select;

import java.util.HashMap;
import java.util.Map;

/**
 * apache commons-text
 * StringSubstitutor
 *
 * <a href="https://commons.apache.org/proper/commons-text/apidocs/org/apache/commons/text/StringSubstitutor.html">...</a>
 */
public class SelectBuilderTest {
    @Test
    public void testBuildFind() {
        Class<?> clazz = ExampleAbc.class;
        String resultMapName = new ResultMapHelper().getResultMapName(clazz);
        String tableName = MapperHelper.getInstance().getTableNameByEntity(clazz);
        Select select = new SelectBuilder().buildFind(resultMapName, tableName);

        XStream xstream = new XStream();
        // 自动检测注解
        xstream.autodetectAnnotations(true);
        System.out.println(xstream.toXML(select));
    }

    @Test
    public void test() {
        Map<String, String> valueMap = new HashMap<>(Map.of(
                "table_name", "example_abc"
        ));
        StringSubstitutor sub = new StringSubstitutor(valueMap);
        String sql = """
                select *
                from ${table_name}""";
        System.out.println(sub.replace(sql));

    }

}
