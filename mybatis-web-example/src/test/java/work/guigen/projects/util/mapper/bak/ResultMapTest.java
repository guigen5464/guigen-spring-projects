//package work.guigen.projects.util.mapper.bak;
//
//import com.thoughtworks.xstream.XStream;
//import org.junit.jupiter.api.Test;
//import work.guigen.projects.util.mapper.FieldResult;
//import work.guigen.projects.util.mapper.IdResult;
//import work.guigen.projects.util.mapper.ResultMap;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class ResultMapTest {
//    @Test
//    public void testBuildResult() {
//        ResultMap builder = ResultMap.builder()
////                .clazz(ExampleAbc.class)
////                .entityId("id")
////                .excludedFieldNames(List.of("updateTime"))
//                .build();
//        System.out.println(new ResultMap().toString());
//    }
//
//    @Test
//    public void test2() {
//        ResultMap resultMap = new ResultMap();
//        resultMap.setId("exampleAbcMap");
//        resultMap.setType("work.guigen.projects.entity.ExampleAbc");
//        resultMap.setIdResult(IdResult.builder().column("id").property("id").build());
//        resultMap.setFieldResults(new ArrayList<>(List.of(
//                FieldResult.builder().column("create_time").property("createTime").build(),
//                FieldResult.builder().column("update_time").property("updateTime").build()
//        )));
//        XStream xstream = new XStream();
//        // 自动检测注解
//        xstream.autodetectAnnotations(true);
//        System.out.println(xstream.toXML(resultMap));
//    }
//
//
//    @Test
//    public void test3() {
//        ResultMap resultMap = new ResultMap();
//        resultMap.setId("exampleAbcMap");
//        resultMap.setType("work.guigen.projects.entity.ExampleAbc");
//        resultMap.setFieldResults(new ArrayList<>(List.of(
//                FieldResult.builder().column("create_time").property("createTime").build(),
//                FieldResult.builder().column("update_time").property("updateTime").build()
//        )));
//        XStream xstream = new XStream();
//        // 自动检测注解
//        xstream.autodetectAnnotations(true);
//        System.out.println(xstream.toXML(resultMap));
//    }
//
//}
