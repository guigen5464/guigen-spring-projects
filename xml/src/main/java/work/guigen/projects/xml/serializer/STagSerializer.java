package work.guigen.projects.xml.serializer;

import org.apache.commons.collections4.CollectionUtils;
import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.Attribute;
import work.guigen.projects.xml.dtd.STag;

import java.util.List;

public class STagSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        STag value = (STag) bean;
        StringBuilder builder = new StringBuilder();
        builder.append("<")
                .append(value.getName());
        if (CollectionUtils.isNotEmpty(value.getAttributes())) {
            for (Attribute attribute : value.getAttributes()) {
                builder.append(" ")
                        .append(serializeField(attribute));
            }
        }
        builder.append(">");
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(STag.class);
    }

}
