package work.guigen.projects.xml.helper.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleAbc;
import work.guigen.projects.xml.dtd.mybatis.InsertElem;

public class InsertElemHelperTest {
    @Test
    public void testRecognizeSave() {
        InsertElem insertElem = new InsertElemHelper().recognizeSave(ExampleAbc.class);
        System.out.println(insertElem.serialize());
    }

}
