package work.guigen.projects.xml.dtd.mybatis;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.ElementSerializer;

/**
 *
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = ElementSerializer.class)
public class IdElem extends ResultFieldElem {

    public IdElem() {
        this(null, null);
    }

    public IdElem(String column, String property) {
        super(column, property);
        getEmptyElemTag().setName("id");
    }

//    /**
//     * 添加null属性
//     * 主要用于展示
//     */
//    public void addNullProperty() {
//        addAttribute(new ColumnAttribute(null));
//        addAttribute(new PropertyAttribute(null));
//    }

}

