package work.guigen.projects.xml.dtd.mybatis.attribute;

import lombok.Data;
import lombok.EqualsAndHashCode;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.Attribute;
import work.guigen.projects.xml.serializer.AttributeSerializer;

@Data
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = AttributeSerializer.class)
public class NamespaceAttribute extends Attribute {

    public NamespaceAttribute() {
        this(null);
    }

    public NamespaceAttribute(String value) {
        super("namespace", value);
    }

}
