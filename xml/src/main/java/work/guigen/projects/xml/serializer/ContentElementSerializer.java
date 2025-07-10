package work.guigen.projects.xml.serializer;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.ContentElement;

import java.util.List;

public class ContentElementSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        ContentElement value = (ContentElement) bean;
        StringBuilder builder = new StringBuilder();
        if (value.getValue() != null) {
            String serializeCode = serializeField(value.getValue());
            if (serializeCode != null) {
                builder.append(serializeCode);
            }
        }
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(ContentElement.class);
    }

}
