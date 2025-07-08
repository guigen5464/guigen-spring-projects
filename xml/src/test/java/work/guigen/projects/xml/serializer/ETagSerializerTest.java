package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.ETag;

public class ETagSerializerTest {
    @Test
    public void test() {
        ETag value = new ETag("mapper");
        System.out.println(new ETagSerializer().serialize(value));
    }

}
