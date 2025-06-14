package work.guigen.projects.util.jackson_dataformat_xml;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.xml.ser.ToXmlGenerator;
import org.junit.jupiter.api.Test;
import work.guigen.projects.util.helper.SqlHelper;

public class RawXmlTest {
    @Test
    public void test() throws JsonProcessingException {
        XmlMapper xmlMapper = new XmlMapper();
        // 启用美化打印（缩进）
        xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);
        // 启用 XML 声明（可选）
        xmlMapper.enable(ToXmlGenerator.Feature.WRITE_XML_DECLARATION);
        String xml = xmlMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(
                        new RawXmlContent("select * from abc \n<where> id = #{id}</where>")
                );
        System.out.println(xml);
    }

    @Test
    public void test2() throws JsonProcessingException {
        XmlMapper xmlMapper = new XmlMapper();
        // 启用美化打印（缩进）
        xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);
        // 启用 XML 声明（可选）
        xmlMapper.enable(ToXmlGenerator.Feature.WRITE_XML_DECLARATION);

        String sql = "select * from abc \n<where> id = #{id}</where>";
        String prettySql = new SqlHelper().addTableBetweenLines(sql);
        String xml = xmlMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(
                        new RawXmlContent(prettySql)
                );
        System.out.println(xml);
    }

    @Test
    public void test3() throws JsonProcessingException {
        XmlMapper xmlMapper = new XmlMapper();
        // 启用美化打印（缩进）
        xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);
        // 启用 XML 声明（可选）
        xmlMapper.enable(ToXmlGenerator.Feature.WRITE_XML_DECLARATION);

        String prettySql = new SqlHelper().addTableBetweenLines(getOneSql);
        String xml = xmlMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(
                        new RawXmlContent(prettySql)
                );
        System.out.println(xml);
    }

    private String getOneSql = """
            select *
            from ${tableName}
            <where>
                id = #{id}
            </where>""";

}
