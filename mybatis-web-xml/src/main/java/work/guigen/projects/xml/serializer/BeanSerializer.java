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
                    Class<? extends BeanSerializer>[] valueSerializerClasses = serializer.serializer();
                    StringBuilder builder = new StringBuilder();
                    for (Class<? extends BeanSerializer> valueSerializerClass : valueSerializerClasses) {
                        BeanSerializer valueSerializer = valueSerializerClass.getDeclaredConstructor().newInstance();
                        builder.append(valueSerializer.serialize(value));
                    }
                    return builder.toString();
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
     * <p>
     * 当要校验的对象为支持的类的子类的话，也会通过校验。
     */
    List<Class<?>> getSupportedClasses();

    default void checkClass(Object bean) {
        if (getSupportedClasses() != null) {
            boolean support = false;
            for (Class<?> supportedClass : getSupportedClasses()) {
                // 如果支持的类 是 要序列化的对象的父类，也会支持
                if (supportedClass.isAssignableFrom(bean.getClass())) {
                    support = true;
                }
            }
            if (!support) {
                throw new IllegalArgumentException("unsupported bean class checked. bean class" + bean.getClass()
                        + ". supported class:" + getSupportedClasses());
            }
        }
    }

}
