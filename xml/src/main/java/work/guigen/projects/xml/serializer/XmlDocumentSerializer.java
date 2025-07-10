package work.guigen.projects.xml.serializer;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.XmlDocument;

import java.util.List;

public class XmlDocumentSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        XmlDocument value = (XmlDocument) bean;
        StringBuilder builder = new StringBuilder();
        if (value.getProlog() != null) {
            builder.append(value.getProlog().serialize());
        }
        if (value.getElement() != null) {
            builder.append(value.getElement().serialize());
        }
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(XmlDocument.class);
    }

}
