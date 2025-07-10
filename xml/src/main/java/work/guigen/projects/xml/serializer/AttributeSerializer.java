package work.guigen.projects.xml.serializer;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.Attribute;

import java.util.List;

public class AttributeSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        Attribute value = (Attribute) bean;
        StringBuilder builder = new StringBuilder();
        builder.append(value.getName())
                .append("=\"")
                .append(value.getValue())
                .append("\"");
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(Attribute.class);
    }

}
