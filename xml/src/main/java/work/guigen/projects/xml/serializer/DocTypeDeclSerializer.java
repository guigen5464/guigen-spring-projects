package work.guigen.projects.xml.serializer;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.DocTypeDecl;

import java.util.List;

public class DocTypeDeclSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        DocTypeDecl value = (DocTypeDecl) bean;
        StringBuilder builder = new StringBuilder();
        builder.append("<!DOCTYPE");
        builder.append(" ")
                .append(value.getName());
        if (value.getExternalID() != null) {
            String serializeCode = serializeField(value.getExternalID());
            if (serializeCode != null) {
                builder.append(serializeCode);
            }
        }
        builder.append(">");
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(DocTypeDecl.class);
    }

}
