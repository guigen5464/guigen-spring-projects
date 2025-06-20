package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.Content;
import work.guigen.projects.xml.dtd.ContentElement;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.projects.xml.dtd.STag;
import work.guigen.projects.xml.dtd.mybatis.attribute.IdAttribute;
import work.guigen.projects.xml.dtd.mybatis.attribute.TypeAttribute;

import java.util.List;

public class ContentSerializerTest {
    @Test
    public void test() {
        Content value = new Content(List.of(
                new ContentElement(
                        new Element(
                                new STag("resultMap",
                                        List.of(
                                                new IdAttribute("userResultMap"),
                                                new TypeAttribute("work.guigen.projects.entity.ExampleAbc"))
                                ), null)
                                .withETag()))
                );
        System.out.println(new ContentSerializer().serialize(value));
    }

    @Test
    public void test2() {
        Content value = new Content(List.of(
                new ContentElement(
                        new Element(
                                new STag("resultMap",
                                        List.of(
                                                new IdAttribute("userResultMap"),
                                                new TypeAttribute("work.guigen.projects.entity.ExampleAbc"))
                                ), null)
                                .withETag()))
                );
        System.out.println(new ContentSerializer().serialize(value));
    }

}
