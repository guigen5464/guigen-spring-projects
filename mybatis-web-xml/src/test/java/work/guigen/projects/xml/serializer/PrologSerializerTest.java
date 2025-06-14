package work.guigen.projects.xml.serializer;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.Prolog;
import work.guigen.projects.xml.dtd.XmlDecl;
import work.guigen.projects.xml.helper.PrologHelper;

public class PrologSerializerTest {
    @Test
    public void test() {
        System.out.println(new PrologSerializer().serialize(new Prolog()));
    }

    @Test
    public void test2() {
        System.out.println(new PrologSerializer().serialize(new PrologHelper().createDefault()));
    }

    @Test
    public void test3() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new PrologSerializer().serialize(new XmlDecl()));
    }

}
