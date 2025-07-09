package work.guigen.projects.xml.helper.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleB;

public class MybatisXmlDocumentHelperTest {

    @Test
    public void testRecognize() {
        System.out.println(new MybatisXmlDocumentHelper().recognize(ExampleB.class).serialize());
    }

    @Test
    public void testGetDefaultXmlDecl() {
        System.out.println(new MybatisXmlDocumentHelper().getDefaultXmlDecl().serialize());
    }

    @Test
    public void testGetDefaultProlog() {
        System.out.println(new MybatisXmlDocumentHelper().getDefaultProlog().serialize());
    }

}
