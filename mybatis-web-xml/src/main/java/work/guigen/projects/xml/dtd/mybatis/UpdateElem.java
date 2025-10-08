package work.guigen.projects.xml.dtd.mybatis;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import work.guigen.io.Serializer;
import work.guigen.projects.xml.dtd.CharData;
import work.guigen.projects.xml.dtd.Content;
import work.guigen.projects.xml.dtd.ContentElement;
import work.guigen.projects.xml.dtd.STag;
import work.guigen.projects.xml.dtd.mybatis.attribute.*;
import work.guigen.projects.xml.serializer.ElementSerializer;
import work.guigen.projects.xml.serializer.common.NewLineSerializer;

import java.util.List;
//import work.guigen.projects.xml.dtd.serializer.UpdateElemSerializer;

/**
 *
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = {ElementSerializer.class, NewLineSerializer.class})
public class UpdateElem extends SqlElem {
    public UpdateElem() {
        this(null, null, null, null);
    }

    /**
     * @param id        id
     * @param whereKeys whereKeys
     * @param ifKeys    ifKeys
     */
    public UpdateElem(String id, List<String> whereKeys, List<String> ifKeys, String value) {

        super(new STag("update", null), null);
        if (id != null) {
            addAttribute(new IdAttribute(id));
        }
//        if (whereKeys != null) {
//            addAttribute(new KeyPropertyAttribute(whereKeys));
//        }
//        if (ifKeys != null) {
//            addAttribute(new KeyColumnAttribute(ifKeys));
//        }
        withETag();
        setContent(new Content(List.of(new ContentElement(new CharData(value)))));
    }

    public void setId(String value) {
        setAttribute(IdAttribute.class, value);
    }

    public void setKeyProperty(String value) {
        setAttribute(KeyPropertyAttribute.class, value);
    }

    public void setKeyColumn(String value) {
        setAttribute(KeyColumnAttribute.class, value);
    }

    public void setUseGeneratedKeys(String value) {
        setAttribute(UseGeneratedKeysAttribute.class, value);
    }

    public void setParameterType(String value) {
        setAttribute(ParameterTypeAttribute.class, value);
    }
}

