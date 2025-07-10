package work.guigen.projects.xml.dtd;


import work.guigen.io.BaseBeanSerializer;
import work.guigen.io.Serializer;

import java.lang.reflect.InvocationTargetException;

public interface SimpleSerializable {

    default String serialize() {
        Serializer serializer = this.getClass().getAnnotation(Serializer.class);
        if (serializer != null) {
            try {
                Class<? extends BaseBeanSerializer>[] valueSerializerClasses = serializer.serializer();
                StringBuilder builder = new StringBuilder();
                for (Class<? extends BaseBeanSerializer> valueSerializerClass : valueSerializerClasses) {
                    BaseBeanSerializer valueSerializer = valueSerializerClass.getDeclaredConstructor().newInstance();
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
