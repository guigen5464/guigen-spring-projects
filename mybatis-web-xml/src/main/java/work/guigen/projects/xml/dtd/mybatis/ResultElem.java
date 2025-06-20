package work.guigen.projects.xml.dtd.mybatis;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.projects.xml.dtd.EmptyElemTag;
import work.guigen.projects.xml.dtd.mybatis.attribute.ColumnAttribute;
import work.guigen.projects.xml.dtd.mybatis.attribute.PropertyAttribute;
import work.guigen.projects.xml.serializer.ElementSerializer;


/**
 *
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = ElementSerializer.class)
public class ResultElem extends Element {

    public ResultElem() {
        this(null, null);
    }

    public ResultElem(String column, String property) {
        super(new EmptyElemTag("result", null));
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

