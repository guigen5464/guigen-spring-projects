package work.guigen.projects.xml.serializer;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public interface BeanSerializer<T> {
    default void serialize(T bean, OutputStream out) throws IOException {
        out.write(serialize(bean).getBytes(StandardCharsets.UTF_8));

    }

    /**
     * 转换成xml文件中对应的部分（应该会包含相应的的制表、换行等）
     */
    String serialize(T bean);

}
