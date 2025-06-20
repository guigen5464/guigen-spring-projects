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
public class IdElem extends Element {

    public IdElem() {
        this(null, null);
    }

    public IdElem(String column, String property) {
        super(new EmptyElemTag("id", null));
        if (column != null) {
            addAttribute(new ColumnAttribute(column));
        }
        if (property != null) {
            addAttribute(new PropertyAttribute(property));
        }
    }

//    /**
//     * 添加null属性
//     * 主要用于展示
//     */
//    public void addNullProperty() {
//        addAttribute(new ColumnAttribute(null));
//        addAttribute(new PropertyAttribute(null));
//    }

    @Override
    public boolean useEmptyElemTag() {
        return true;
    }

}

