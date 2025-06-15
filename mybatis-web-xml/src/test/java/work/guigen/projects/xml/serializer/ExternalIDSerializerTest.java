package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.helper.ExternalIDHelper;

public class ExternalIDSerializerTest {
    @Test
    public void test() {
        System.out.println(new ExternalIDSerializer().serialize(new ExternalIDHelper().createDefault()));
    }

}
