package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.EmptyElemTag;
import work.guigen.projects.xml.dtd.mybatis.attribute.ColumnAttribute;
import work.guigen.projects.xml.dtd.mybatis.attribute.PropertyAttribute;

import java.util.List;

public class EmptyElemTagSerializerTest {
    @Test
    public void test() {
        EmptyElemTag value = new EmptyElemTag();
//        System.out.println(new EmptyElemTagSerializer().serialize(value));
        System.out.println(new EmptyElemTagSerializer().serialize(
                new EmptyElemTag("id", List.of(
                        new ColumnAttribute("id"),
                        new PropertyAttribute("id")
                ))
        ));
        System.out.println(new EmptyElemTagSerializer().serialize(
                new EmptyElemTag("result", List.of(
                        new ColumnAttribute("create_time"),
                        new PropertyAttribute("createTime")
                ))
        ));
        System.out.println(new EmptyElemTagSerializer().serialize(
                new EmptyElemTag("result", List.of(
                        new ColumnAttribute("update_time"),
                        new PropertyAttribute("updateTime")
                ))
        ));
    }

}
