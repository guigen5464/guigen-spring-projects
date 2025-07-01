package work.guigen.projects.xml.test;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.test.entity.EmptyFieldClass;

import java.lang.reflect.Field;
import java.util.Arrays;

public class ClassTest {
    @Test
    public void test() {
        Field[] fields = EmptyFieldClass.class.getDeclaredFields();
        System.out.println(Arrays.toString(fields));
        System.out.println();
        System.out.println(fields.length);
        for (Field field : fields) {
            System.out.println(field);
        }
    }

}
