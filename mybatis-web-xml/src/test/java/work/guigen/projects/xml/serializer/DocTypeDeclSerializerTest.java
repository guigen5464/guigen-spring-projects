package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.helper.DocTypeDeclHelper;

public class DocTypeDeclSerializerTest {
    @Test
    public void test() {
        System.out.println(new DocTypeDeclSerializer().serialize(new DocTypeDeclHelper().createDefault()));
    }

}
