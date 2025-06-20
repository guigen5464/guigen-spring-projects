package work.guigen.projects.xml.serializer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.mybatis.SelectElem;
import work.guigen.projects.xml.serializer.ElementSerializer;

public class SelectElemSerializerTest {
    @Test
    public void test() {
        SelectElem value = new SelectElem();
        value.setId("find");
        value.setResultMap("userResultMap");
        value.setValue("""
                select *
                from example_abc""");
        System.out.println(value.serialize());
//        System.out.println(new ElementSerializer().serialize(value));
    }

}
