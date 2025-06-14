package work.guigen.projects.util.builder;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.xml.ser.ToXmlGenerator;
import org.apache.commons.text.StringSubstitutor;
import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleAbc;
import work.guigen.projects.util.helper.MapperHelper;
import work.guigen.projects.util.helper.ResultMapHelper;
import work.guigen.projects.util.helper.SqlHelper;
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
    public void testBuildFind() throws JsonProcessingException {
        Class<?> clazz = ExampleAbc.class;
        String resultMapName = new ResultMapHelper().getResultMapName(clazz);
        String tableName = MapperHelper.getInstance().getTableNameByEntity(clazz);
//        Select select = new SelectBuilder().buildFind(resultMapName, tableName);
        String sql = new SelectBuilder().buildFindSql(tableName);

        XmlMapper xmlMapper = new XmlMapper();
        // 启用美化打印（缩进）
//        xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);
        // 启用 XML 声明（可选）
        xmlMapper.enable(ToXmlGenerator.Feature.WRITE_XML_DECLARATION);


        String xml = xmlMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(
                        Select.builder()
                                .id("find")
                                .resultMap("userResultMap")
                                .content(new SqlHelper().addTableBetweenLines(sql))
                                .build()
                );
        System.out.println(xml);

    }

    @Test
    public void testBuildGetOne() throws JsonProcessingException {
        Class<?> clazz = ExampleAbc.class;
        String resultMapName = new ResultMapHelper().getResultMapName(clazz);
        String tableName = MapperHelper.getInstance().getTableNameByEntity(clazz);
        Select select = new SelectBuilder().buildGetOne(resultMapName, tableName);

        XmlMapper xmlMapper = new XmlMapper();
        String xml = xmlMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(select);
        System.out.println(xml);
    }

    /**
     * 序列化过程中尖括号不好处理
     */
//    @Test
//    public void testBuildData() {
//        Select select = new Select();
//        select.setId("123");
//        select.setResultMap("testMap");
//        select.setContent("""
//                select *
//                from ${tableName}
//                <where>
//                    id = #{id}
//                </where>""");
//
//        XStream xstream = XStreamHelper.getDefaultXStream();
////        // 自动检测注解
////        xstream.autodetectAnnotations(true);
//        xstream.processAnnotations(Select.class);
//        System.out.println(xstream.toXML(select));
//    }
    @Test
    public void testBuildData() {
        Select select = Select.builder()
                .id("getUser")
                .resultMap("userResult")
                .content("""
                        select *
                        from ${tableName}
                        <where>
                            id = #{id}
                        </where>""")
                .build();

//        XStream xstream = new XStream();
//        xstream.processAnnotations(Select.class);
//        xstream.allowTypes(new Class[]{Select.class});
//
//        System.out.println(xstream.toXML(select));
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
