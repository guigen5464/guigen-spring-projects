package work.guigen.projects.xml.serializer;

import org.apache.commons.lang3.StringUtils;
import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.Prolog;

import java.util.List;

public class PrologSerializer implements DefaultBeanSerializer {

    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        StringBuilder builder = new StringBuilder();
        String xmlDecl = serializeField(((Prolog) bean).getXmlDecl());
        if (StringUtils.isNotBlank(xmlDecl)) {
            builder.append(xmlDecl).append("\n");
        }
        String docTypeDecl = serializeField(((Prolog) bean).getDocTypeDecl());
        if (StringUtils.isNotBlank(docTypeDecl)) {
            builder.append(docTypeDecl).append("\n");
        }
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(Prolog.class);
    }

}
