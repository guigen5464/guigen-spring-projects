package work.guigen.projects.xml.dtd.mybatis;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.*;
import work.guigen.projects.xml.dtd.mybatis.attribute.*;
import work.guigen.projects.xml.serializer.ElementSerializer;
import work.guigen.projects.xml.serializer.common.NewLineSerializer;

import java.util.List;

/**
 *
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = {ElementSerializer.class, NewLineSerializer.class})
public class SelectElem extends SqlElem {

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
    
	public void setId(String value) {
	    setAttribute(IdAttribute.class, value);
	}

	public void setResultMap(String value) {
	    setAttribute(ResultMapAttribute.class, value);
	}

}
