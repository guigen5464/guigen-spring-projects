package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.Attribute;

public class AttributeSerializerTest {
    @Test
    public void test() {
        Attribute value = new Attribute("id", "userResultMap");
        System.out.println(new AttributeSerializer().serialize(value));
    }

}
