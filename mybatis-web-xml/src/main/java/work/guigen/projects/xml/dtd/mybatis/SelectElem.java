package work.guigen.projects.xml.dtd.mybatis;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.*;
import work.guigen.projects.xml.dtd.mybatis.attribute.IdAttribute;
import work.guigen.projects.xml.dtd.mybatis.attribute.ResultMapAttribute;
import work.guigen.projects.xml.serializer.ElementSerializer;

import java.util.List;

/**
 *
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = ElementSerializer.class)
public class SelectElem extends Element {

    public SelectElem() {
        this(null, null);
    }

    public SelectElem(String id, String resultMap) {
        this(id, resultMap, null);
    }

    public SelectElem(String id, String resultMap, String value) {
        super(new STag("select", null), null);
        if (id != null) {
            addAttribute(new IdAttribute(id));
        }
        if (resultMap != null) {
            addAttribute(new ResultMapAttribute(resultMap));
        }
        withETag();
        setContent(new Content(List.of(new ContentElement(new CharData(value)))));
    }

    public void setValue(String value) {
        setContent(new Content(List.of(new ContentElement(new CharData(value)))));
    }

    public String getValue() {
        makeSureNotNullContent();
        List<ContentElement> contentElements = getContentElements();
        if (!contentElements.isEmpty()) {
            DepthAware depthAware = contentElements.getFirst().getValue();
            if (depthAware instanceof CharData bean) {
                return bean.getValue();
            }
        }
        return null;
    }

    public void setId(String value) {
        setAttribute(IdAttribute.class, value);
    }

    public void setResultMap(String value) {
        setAttribute(ResultMapAttribute.class, value);
    }

}

