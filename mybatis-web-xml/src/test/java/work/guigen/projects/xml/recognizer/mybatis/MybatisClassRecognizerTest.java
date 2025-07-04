package work.guigen.projects.xml.recognizer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleAbc;
import work.guigen.projects.xml.dtd.mybatis.IdElem;
import work.guigen.projects.xml.dtd.mybatis.ResultElem;
import work.guigen.projects.xml.helper.ElementHelper;
import work.guigen.projects.xml.helper.mybatis.IdElemHelper;
import work.guigen.projects.xml.helper.mybatis.ResultElemHelper;

import java.util.List;

public class MybatisClassRecognizerTest {
    @Test
    public void testRecognizeIdElem() {
        IdElem idElem = new IdElemHelper().recognizeIdElem(ExampleAbc.class);
//        System.out.println(idElem);
        System.out.println(new ElementHelper().toString(idElem));
        System.out.println();
        List<ResultElem> resultElems = new ResultElemHelper().recognizeResultElems(ExampleAbc.class);
        for (ResultElem resultElem : resultElems) {
            System.out.println(new ElementHelper().toString(resultElem));
        }
    }


}
