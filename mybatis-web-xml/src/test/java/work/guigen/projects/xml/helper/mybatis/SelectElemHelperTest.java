package work.guigen.projects.xml.helper.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleAbc;
import work.guigen.projects.xml.dtd.mybatis.SelectElem;

public class SelectElemHelperTest {
    @Test
    public void testRecognizeFind() {
        SelectElem selectElem = new SelectElemHelper().recognizeFind(ExampleAbc.class);
        System.out.println(selectElem.serialize());
        SelectElem getOneElem = new SelectElemHelper().recognizeGetOne(ExampleAbc.class);
        System.out.println(getOneElem.serialize());
    }

}
