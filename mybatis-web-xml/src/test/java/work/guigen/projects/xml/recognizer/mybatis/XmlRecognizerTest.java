package work.guigen.projects.xml.recognizer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleB;
import work.guigen.projects.entity.Person;
import work.guigen.projects.xml.dtd.mybatis.IdElem;
import work.guigen.projects.xml.dtd.mybatis.ResultElem;
import work.guigen.projects.xml.helper.ElementHelper;
import work.guigen.projects.xml.helper.mybatis.IdElemHelper;
import work.guigen.projects.xml.helper.mybatis.ResultElemHelper;

import java.util.List;

public class XmlRecognizerTest {
    public static void main(String[] args) {
        Class<?> clazz = ExampleB.class;
        String relativeParentPath = "src\\test\\resources\\mapper";
        String filePath = new XmlRecognizer().getDefaultMapperFilePath(ExampleB.class, relativeParentPath);

//        new XmlRecognizer().createFile(clazz, filePath);
        new XmlRecognizer().createFile(clazz, "mybatis-web-xml", relativeParentPath);
    }

    @Test
    public void testRecognizeIdElem() {
        IdElem idElem = new IdElemHelper().recognizeIdElem(ExampleB.class);
//        System.out.println(idElem);
        System.out.println(new ElementHelper().toString(idElem));
        System.out.println();
        List<ResultElem> resultElems = new ResultElemHelper().recognizeResultElems(ExampleB.class);
        for (ResultElem resultElem : resultElems) {
            System.out.println(new ElementHelper().toString(resultElem));
        }
    }


}
