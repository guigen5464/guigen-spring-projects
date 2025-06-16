package work.guigen.projects.xml.serializer;

import work.guigen.projects.xml.annotation.Serializer;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public interface BeanSerializer {
    default void serialize(Object bean, OutputStream out) throws IOException {
        out.write(serialize(bean).getBytes(StandardCharsets.UTF_8));

    }

    /**
     * 转换成xml文件中对应的部分（应该会包含相应的的制表、换行等）
     */
    String serialize(Object bean);

    default String serializeField(Object value) {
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

    /**
     * 为null表示都支持
     * 为empty list表示都不支持
     */
    List<Class<?>> getSupportedClasses();

    default void checkClass(Object bean) {
        if (getSupportedClasses() != null && !getSupportedClasses().contains(bean.getClass())) {
            throw new IllegalArgumentException("unsupported bean class checked. bean class" + bean.getClass()
                    + ". supported class:" + getSupportedClasses());
        }
    }

}
