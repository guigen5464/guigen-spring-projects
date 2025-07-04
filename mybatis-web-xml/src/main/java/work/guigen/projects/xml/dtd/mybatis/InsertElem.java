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
public class InsertElem extends SqlElem {

    public InsertElem() {
        this(null, null, null, null, null);
    }

    public InsertElem(String id, String keyProperty, String keyColumn, String useGeneratedKeys, String parameterType) {
        this(id, keyProperty, keyColumn, useGeneratedKeys, parameterType, null);
    }
    
	/**
	 * @param id               id
	 * @param keyProperty      keyProperty
	 * @param keyColumn        keyColumn
	 * @param useGeneratedKeys useGeneratedKeys。true or false
	 * @param parameterType    parameterType
	 * @param value            value
	 */
    public InsertElem(String id, String keyProperty, String keyColumn, String useGeneratedKeys, String parameterType, String value) {
        super(new STag("insert", null), null);
		if (id != null) {
		    addAttribute(new IdAttribute(id));
		}
		if (keyProperty != null) {
		    addAttribute(new KeyPropertyAttribute(keyProperty));
		}
		if (keyColumn != null) {
		    addAttribute(new KeyColumnAttribute(keyColumn));
		}
		if (useGeneratedKeys != null) {
		    addAttribute(new UseGeneratedKeysAttribute(useGeneratedKeys));
		}
		if (parameterType != null) {
		    addAttribute(new ParameterTypeAttribute(parameterType));
		}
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
