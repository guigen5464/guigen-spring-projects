package work.guigen.projects.xml.serializer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.entity.ExampleAbc;
import work.guigen.projects.xml.dtd.Content;
import work.guigen.projects.xml.dtd.ContentElement;
import work.guigen.projects.xml.dtd.mybatis.IdElem;
import work.guigen.projects.xml.dtd.mybatis.ResultElem;
import work.guigen.projects.xml.dtd.mybatis.ResultMapElem;
import work.guigen.projects.xml.helper.mybatis.ResultMapElemHelper;
import work.guigen.projects.xml.serializer.ElementSerializer;

import java.util.List;

public class ResultMapElemSerializerTest {
    @Test
    public void testCreate() {
//        ResultMapElem value = new ResultMapElem("userResultMap", "work.guigen.projects.entity.ExampleAbc");
        ResultMapElem value = new ResultMapElemHelper().create("userResultMap", ExampleAbc.class);
//        System.out.println(new ElementSerializer().serialize(value));
        value.setContent(new Content(
                List.of(
                        new ContentElement(new IdElem("id", "id")),
                        new ContentElement(new ResultElem("create_time", "createTime")),
                        new ContentElement(new ResultElem("update_time", "updateTime"))
                )));
        System.out.println(new ElementSerializer().serialize(value));
    }

    @Test
    public void testRecognize() {
        ResultMapElem value = new ResultMapElemHelper().recognize(ExampleAbc.class);
//        System.out.println(value);
        System.out.println(new ElementSerializer().serialize(value));
    }

}
