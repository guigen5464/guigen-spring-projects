package work.guigen.projects.xml.serializer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.mybatis.InsertElem;
import work.guigen.projects.xml.serializer.ElementSerializer;

public class InsertElemSerializerTest {
    @Test
    public void test() {
        InsertElem value = new InsertElem();
        System.out.println(new ElementSerializer().serialize(value));
    }

}
