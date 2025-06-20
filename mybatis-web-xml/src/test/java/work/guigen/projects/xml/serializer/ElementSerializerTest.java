package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.projects.xml.dtd.STag;
import work.guigen.projects.xml.dtd.mybatis.attribute.NamespaceAttribute;

import java.util.List;

public class ElementSerializerTest {
    @Test
    public void test() {
        Element value = new Element(new STag("mapper", List.of(
                new NamespaceAttribute("work.guigen.projects.dao.ExampleAbcDao")
        )), null, null);
        System.out.println(new ElementSerializer().serialize(value));
    }

}
