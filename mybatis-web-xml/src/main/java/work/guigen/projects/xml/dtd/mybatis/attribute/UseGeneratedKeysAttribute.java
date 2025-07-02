package work.guigen.projects.xml.dtd.mybatis.attribute;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.Attribute;
import work.guigen.projects.xml.serializer.AttributeSerializer;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = AttributeSerializer.class)
public class UseGeneratedKeysAttribute extends Attribute {

    public UseGeneratedKeysAttribute() {
        this(null);
    }

    public UseGeneratedKeysAttribute(String value) {
        super("useGeneratedKeys", value);
    }

}
