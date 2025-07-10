package work.guigen.projects.xml.serializer.common;


import work.guigen.io.DefaultBeanSerializer;

import java.util.List;

public class NewLineSerializer implements DefaultBeanSerializer {
    /**
     * 在原来的结果后面添加换行
     */
    @Override
    public String serialize(Object bean) {
        return "\n";
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return null;
    }

}
