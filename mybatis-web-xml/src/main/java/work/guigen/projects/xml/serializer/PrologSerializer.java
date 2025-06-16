package work.guigen.projects.xml.serializer;

import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.Prolog;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

public class PrologSerializer implements BeanSerializer {

    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        return serializeField(((Prolog) bean).getXmlDecl());
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(Prolog.class);
    }

}
