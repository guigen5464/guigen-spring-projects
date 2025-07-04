package work.guigen.projects.xml.dtd.mybatis;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.Content;
import work.guigen.projects.xml.dtd.ContentElement;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.projects.xml.dtd.STag;
import work.guigen.projects.xml.dtd.mybatis.attribute.IdAttribute;
import work.guigen.projects.xml.dtd.mybatis.attribute.TypeAttribute;
import work.guigen.projects.xml.serializer.ElementSerializer;
import work.guigen.projects.xml.serializer.common.NewLineSerializer;

import java.util.ArrayList;
import java.util.List;


/**
 *
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = {ElementSerializer.class, NewLineSerializer.class})
public class ResultMapElem extends Element {

    public ResultMapElem() {
        this(null, null);
    }

    public ResultMapElem(String id, String type) {
        this(id, type, null);
    }

    public ResultMapElem(String id, String type, List<? extends Element> elements) {
        super(new STag("resultMap", null), null);
        if (id != null) {
            addAttribute(new IdAttribute(id));
        }
        if (type != null) {
            addAttribute(new TypeAttribute(type));
        }
        withETag();
        List<ContentElement> contentElements = new ArrayList<>();
        if (elements != null) {
            for (Element element : elements) {
                contentElements.add(new ContentElement(element));
            }
        }
        setContent(new Content(contentElements));
    }

    /**
     * 也要考虑能不能通过注解的方式实现
     */
    public void setId(String value) {
        setAttribute(IdAttribute.class, value);
    }

    /**
     * 也要考虑能不能通过注解的方式实现
     */
    public void setType(String value) {
        setAttribute(TypeAttribute.class, value);
    }

}

