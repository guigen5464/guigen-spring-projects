package work.guigen.projects.xml.dtd;

import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.BeanSerializer;

import java.lang.reflect.InvocationTargetException;

public interface SimpleSerializable {

    default String serialize() {
        Serializer serializer = this.getClass().getAnnotation(Serializer.class);
        if (serializer != null) {
            try {
                Class<? extends BeanSerializer>[] valueSerializerClasses = serializer.serializer();
                StringBuilder builder = new StringBuilder();
                for (Class<? extends BeanSerializer> valueSerializerClass : valueSerializerClasses) {
                    BeanSerializer valueSerializer = valueSerializerClass.getDeclaredConstructor().newInstance();
                    builder.append(valueSerializer.serialize(this));
                }
                return builder.toString();
            } catch (NoSuchMethodException | InvocationTargetException | InstantiationException |
                     IllegalAccessException e) {
                throw new IllegalArgumentException(e);
            }
        }
        return null;
    }

}
