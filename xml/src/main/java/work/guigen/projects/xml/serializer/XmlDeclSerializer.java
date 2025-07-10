package work.guigen.projects.xml.serializer;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.XmlDecl;

import java.util.List;

public class XmlDeclSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        XmlDecl value = (XmlDecl) bean;
        StringBuilder builder = new StringBuilder();
        builder.append("<?xml");
        // 附加version、encoding属性
        if (value.getVersion() != null) {
            builder.append(" version=\"")
                    .append(value.getVersion())
                    .append("\"");
        }
        if (value.getEncoding() != null) {
            builder.append(" encoding=\"")
                    .append(value.getEncoding())
                    .append("\"");
        }
        builder.append(" ?>");
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(XmlDecl.class);
    }

}
