package work.guigen.projects.xml.dtd.mybatis;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.ContentElement;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.projects.xml.dtd.STag;
import work.guigen.projects.xml.dtd.mybatis.attribute.NamespaceAttribute;
import work.guigen.projects.xml.serializer.ElementSerializer;

/**
 * Mapper Element
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = ElementSerializer.class)
public class MapperElem extends Element {

    public MapperElem() {
        this(null);
    }

    public MapperElem(String namespace) {
        super(new STag("mapper", null), null);
        if (namespace != null) {
            addAttribute(new NamespaceAttribute(namespace));
        }
        withETag();
    }

    public void addContentElement(ContentElement contentElement) {
        makeSureNotNullContent();
        getContent().makeSureNotNullContentElements();
        getContent().getContentElements().add(contentElement);
    }

    public void addResultMap(ResultMapElem item) {
        addContentElement(new ContentElement(item));
    }

    public void addSelect(SelectElem item) {
        addContentElement(new ContentElement(item));
    }

    public void setNamespace(String namespace) {
        setAttribute(NamespaceAttribute.class, namespace);
    }

    /**
     * TODO 添加一些常用的用来操作的方法
     */

}

