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

    public String serializeField(Object value) {
        if (value != null) {
            Serializer serializer = value.getClass().getAnnotation(Serializer.class);
            if (serializer != null) {
                try {
                    Class<? extends BeanSerializer> valueSerializerClass = serializer.serializer();
                    BeanSerializer valueSerializer = valueSerializerClass.getDeclaredConstructor().newInstance();
                    return valueSerializer.serialize(value);
                } catch (NoSuchMethodException | InvocationTargetException | InstantiationException |
                         IllegalAccessException e) {
                    throw new IllegalArgumentException(e);
                }
            }
        }
        return null;
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(Prolog.class);
    }

}
