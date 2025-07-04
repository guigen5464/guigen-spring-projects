package work.guigen.projects.xml.dtd.mybatis.attribute;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.annotation.Serializer;

import java.lang.reflect.InvocationTargetException;

public class IdAttributeTest {
    @Test
    public void test() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        IdAttribute value = new IdAttribute("userResultMap");
        // System.out.println(new AttributeSerializer().serialize(value));
        System.out.println(IdAttribute.class.getAnnotation(Serializer.class)
                .serializer()[0]
                .getDeclaredConstructor()
                .newInstance()
                .serialize(value));
    }

}
