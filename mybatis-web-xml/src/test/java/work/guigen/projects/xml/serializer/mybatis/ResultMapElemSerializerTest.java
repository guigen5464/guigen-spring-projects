package work.guigen.projects.xml.serializer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.mybatis.ResultMapElem;
import work.guigen.projects.xml.serializer.ElementSerializer;

public class ResultMapElemSerializerTest {
    @Test
    public void test() {
        ResultMapElem value = new ResultMapElem("userResultMap", "work.guigen.projects.entity.ExampleAbc");
        System.out.println(new ElementSerializer().serialize(value));
//        value.setContent();
        System.out.println(new ElementSerializer().serialize(value));
    }

}
