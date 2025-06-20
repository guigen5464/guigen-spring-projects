package work.guigen.projects.xml.serializer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.mybatis.ResultElem;
import work.guigen.projects.xml.serializer.ElementSerializer;

public class ResultElemSerializerTest {
    @Test
    public void test() {
        ResultElem value = new ResultElem();
        System.out.println(new ElementSerializer().serialize(value));
    }

}
