package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.helper.XmlDeclHelper;

public class XmlDeclSerializerTest {
    @Test
    public void test() {
        System.out.println(new XmlDeclSerializer().serialize(new XmlDeclHelper().createDefault()));
    }

}
