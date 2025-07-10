package work.guigen.projects.xml.serializer;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.ExternalID;

import java.util.List;

public class ExternalIDSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        ExternalID value = (ExternalID) bean;
        StringBuilder builder = new StringBuilder();
        if (value.getExternalIDType() != null) {
            // 主动换行
            builder.append("\n\t\t")
                    .append(value.getExternalIDType());
        }
        if (value.getPubIdLiteral() != null) {
            builder.append(" \"")
                    .append(value.getPubIdLiteral())
                    .append("\"");
        }
        if (value.getSystemLiteral() != null) {
            // 主动换行
            builder.append("\n\t\t")
                    .append("\"")
                    .append(value.getSystemLiteral())
                    .append("\"");
        }
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(ExternalID.class);
    }

}
