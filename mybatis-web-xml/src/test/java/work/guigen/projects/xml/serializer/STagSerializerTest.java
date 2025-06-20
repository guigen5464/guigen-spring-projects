package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.STag;
import work.guigen.projects.xml.dtd.mybatis.attribute.NamespaceAttribute;

import java.util.List;

public class STagSerializerTest {
    @Test
    public void test() {
        STag value = new STag();
        System.out.println(new STagSerializer().serialize(value));
        System.out.println(new STagSerializer().serialize(
                new STag("mapper", List.of(
                        new NamespaceAttribute("work.guigen.projects.dao.ExampleAbcDao")
                ))
        ));
    }

}
