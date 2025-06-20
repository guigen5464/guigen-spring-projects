package work.guigen.projects.xml.dtd.mybatis.attribute;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.serializer.AttributeSerializer;

import java.lang.reflect.InvocationTargetException;

public class TypeAttributeTest {
    @Test
    public void test() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        TypeAttribute value = new TypeAttribute("work.guigen.projects.entity.ExampleAbc");
        System.out.println(new AttributeSerializer().serialize(value));
    }

}
