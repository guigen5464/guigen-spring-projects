package work.guigen.projects.util;

import com.thoughtworks.xstream.XStream;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleAbc;
import work.guigen.projects.util.mapper.FieldResult;
import work.guigen.projects.util.mapper.IdResult;
import work.guigen.projects.util.mapper.ResultMap;
import work.guigen.util.CaseUtils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class ResultMapperBuilderTest {
    FieldResultBuilder fieldResultBuilder = new FieldResultBuilder();

    @Test
    public void testBuildResultMap() {
        ResultMapperBuilder builder = new ResultMapperBuilder();
//        builder.buildResultMap();
    }


    @Test
    public void test() {
        Class<?> clazz = ExampleAbc.class;
        String id = "id";

        String typeName = clazz.getName();
        // type
        System.out.println(typeName);
        System.out.println("type:\t\t" + clazz.getSimpleName());
        // resultMap
        // 首字母缩小
//        String uncapitalizeSimpleName = StringUtils.uncapitalize(clazz.getSimpleName());
//        System.out.println(uncapitalizeSimpleName);
        String resultMapName = StringUtils.uncapitalize(clazz.getSimpleName()) + "ResultMap";
        System.out.println("resultMap:\t" + resultMapName);
        //
        for (Field field : clazz.getDeclaredFields()) {
            System.out.println(field.getName());
            // 驼峰问题
            System.out.println(CaseUtils.camelToSnake(field.getName()));
        }
    }

    @Test
    public void build() {
        // TODO 暂时没写测试代码验证 MapperId 和 MapperExclude 一起使用会不会报错。报错请通知开发者
        Class<?> clazz = ExampleAbc.class;

        XStream xstream = new XStream();
        // 自动检测注解
        xstream.autodetectAnnotations(true);
        System.out.println(xstream.toXML(new ResultMapperBuilder().buildResultMap(clazz)));

    }


    @Test
    public void test2() {
        ResultMap resultMap = new ResultMap();
        resultMap.setId("exampleAbcMap");
        resultMap.setType("work.guigen.projects.entity.ExampleAbc");
        resultMap.setIdResult(IdResult.builder().column("id").property("id").build());
        resultMap.setFieldResults(new ArrayList<>(List.of(
                FieldResult.builder().column("create_time").property("createTime").build(),
                FieldResult.builder().column("update_time").property("updateTime").build()
        )));
        XStream xstream = new XStream();
        // 自动检测注解
        xstream.autodetectAnnotations(true);
        System.out.println(xstream.toXML(resultMap));
    }

}
