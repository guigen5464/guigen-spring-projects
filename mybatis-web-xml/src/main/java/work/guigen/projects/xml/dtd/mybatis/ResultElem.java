package work.guigen.projects.xml.dtd.mybatis;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.EmptyElemTag;
import work.guigen.projects.xml.serializer.ElementSerializer;


/**
 *
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = ElementSerializer.class)
public class ResultElem extends ResultFieldElem {

    public ResultElem() {
        this(null, null);
    }

    public ResultElem(String column, String property) {
        super(column, property);
        getEmptyElemTag().setName("result");
    }

}

