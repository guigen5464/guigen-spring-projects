package work.guigen.projects.xml.dtd;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.AttributeSerializer;

/**
 *
 */
@Getter
@Setter
@NoArgsConstructor
@Serializer(serializer = AttributeSerializer.class)
public class Attribute {
    private String name;
    private String value;

    public Attribute(String name, String value) {
        this.name = name;
        this.value = value;
    }

    @Override
    public String toString() {
        return name + "=\"" + value + "\"";
//        return this.getClass().getSimpleName() + "(" + name + "=\"" + value + "\")";
//        return "Attribute(name=" + name + ", value=" + this.getValue() + ")";
    }

}

