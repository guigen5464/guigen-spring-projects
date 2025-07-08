package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.CharData;

public class CharDataSerializerTest {
    @Test
    public void test() {
        CharData value = new CharData("""
                select *
                from example_abc""");
        value.setDepth(2);
        System.out.println(new CharDataSerializer().serialize(value));
    }

}
