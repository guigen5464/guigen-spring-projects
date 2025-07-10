package work.guigen.projects.xml.serializer;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.ETag;

import java.util.List;

public class ETagSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        ETag value = (ETag) bean;
        return "</" + value.getName() + ">";
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(ETag.class);
    }

}
