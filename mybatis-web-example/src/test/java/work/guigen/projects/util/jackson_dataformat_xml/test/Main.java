package work.guigen.projects.util.jackson_dataformat_xml.test;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        FieldMapping idField = new FieldMapping("id", "id");
        FieldMapping createTime = new FieldMapping("create_time", "createTime");
        FieldMapping updateTime = new FieldMapping("update_time", "updateTime");

        ResultMap.IdWrapper idWrapper = new ResultMap.IdWrapper();
        idWrapper.setProperty("id");
        idWrapper.setColumn("id abc");

        ResultMap resultMap = ResultMap.builder()
                .id("userResultMap")
                .type("work.guigen.projects.entity.ExampleAbc")
                .idWrapper(idWrapper)
                .resultFields(List.of(createTime, updateTime))
                .build();

        XmlMapper xmlMapper = new XmlMapper();
        String xml = xmlMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(resultMap);

        System.out.println(xml);
    }
}