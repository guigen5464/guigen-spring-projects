package work.guigen.projects.xml.helper.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleB;
import work.guigen.projects.xml.dtd.mybatis.MapperElem;

public class MapperElemHelperTest {
    @Test
    public void testRecognize() {
        MapperElem mapperElem = new MapperElemHelper().recognize(ExampleB.class);
        System.out.println(mapperElem.serialize());
    }

}
