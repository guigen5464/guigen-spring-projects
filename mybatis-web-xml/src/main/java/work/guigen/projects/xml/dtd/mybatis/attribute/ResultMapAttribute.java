package work.guigen.projects.xml.dtd.mybatis.attribute;

import lombok.Data;
import lombok.EqualsAndHashCode;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.Attribute;
import work.guigen.projects.xml.serializer.AttributeSerializer;

@Data
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = AttributeSerializer.class)
public class ResultMapAttribute extends Attribute {

    public ResultMapAttribute() {
        this(null);
    }

    public ResultMapAttribute(String value) {
        super("resultMap", value);
    }

}
