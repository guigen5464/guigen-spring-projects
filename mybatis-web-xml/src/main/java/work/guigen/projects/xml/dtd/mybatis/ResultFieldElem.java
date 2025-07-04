package work.guigen.projects.xml.dtd.mybatis;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.projects.xml.dtd.mybatis.attribute.ColumnAttribute;
import work.guigen.projects.xml.dtd.mybatis.attribute.PropertyAttribute;
import work.guigen.projects.xml.serializer.ElementSerializer;


/**
 *
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = ElementSerializer.class)
public class ResultFieldElem extends Element {
    public ResultFieldElem() {
        this(null, null);
    }

    public ResultFieldElem(String column, String property) {
        if (column != null) {
            addAttribute(new ColumnAttribute(column));
        }
        if (property != null) {
            addAttribute(new PropertyAttribute(property));
        }
    }

    @Override
    public boolean useEmptyElemTag() {
        return true;
    }

}

