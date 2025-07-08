package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.ContentElement;

public class ContentElementSerializerTest {
    @Test
    public void test() {
        ContentElement value = new ContentElement();
        System.out.println(new ContentElementSerializer().serialize(value));
    }

}
