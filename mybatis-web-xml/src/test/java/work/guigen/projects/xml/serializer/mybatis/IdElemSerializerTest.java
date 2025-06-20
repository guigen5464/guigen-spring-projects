package work.guigen.projects.xml.serializer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.mybatis.IdElem;
import work.guigen.projects.xml.serializer.ElementSerializer;

public class IdElemSerializerTest {
    @Test
    public void test() {
        IdElem value = new IdElem("id", "id");
        System.out.println(new ElementSerializer().serialize(value));
    }

}
