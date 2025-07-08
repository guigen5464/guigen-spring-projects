package work.guigen.projects.xml.builder;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleAbc;
import work.guigen.util.CaseUtils;

import java.lang.reflect.Field;

/**
 * xstream
 * <a href="https://x-stream.github.io/alias-tutorial.html">...</a>
 */
public class ResultMapperBuilderTest {


    @Test
    public void test() {
        Class<?> clazz = ExampleAbc.class;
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



}
