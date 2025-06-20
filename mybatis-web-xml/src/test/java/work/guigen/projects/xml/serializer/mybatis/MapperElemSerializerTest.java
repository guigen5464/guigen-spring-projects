package work.guigen.projects.xml.serializer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.mybatis.*;
import work.guigen.projects.xml.serializer.ElementSerializer;

public class MapperElemSerializerTest {
    @Test
    public void test() {
        MapperElem value = new MapperElem();
        value.setNamespace("work.guigen.projects.dao.ExampleAbcDao");
//        System.out.println(new ElementSerializer().serialize(value));
//        System.out.println(new ElementSerializer().serialize(
//                new MapperElem("work.guigen.projects.dao.ExampleAbcDao")
//        ));
        ResultMapElem resultMap = new ResultMapElem();
        // TODO 可以考虑下能不能改成注解的方式，现在每个都写有些麻烦。
        // 实际上也可以都写在 Element类里，子类继承。实现的时候添加一个方法看是否支持这种属性，但实际上也有些不方便
        resultMap.setId("userResultMap");
        resultMap.setType("work.guigen.projects.entity.ExampleAbc");
        resultMap.addContentItem(new IdElem("id", "id"));
        resultMap.addContentItem(new ResultElem("create_time", "createTime"));
        resultMap.addContentItem(new ResultElem("update_time", "updateTime"));

        value.addResultMap(resultMap);
        value.addSelect(new SelectElem("find", "userResultMap", """
                select *
                from example_abc"""));
//        System.out.println(new ElementSerializer().serialize(resultMap));
        System.out.println(new ElementSerializer().serialize(value));
//        System.out.println(new ElementSerializer().serialize(new ResultMapElem("userResultMap", "work.guigen.projects.entity.ExampleAbc")));

    }

}
