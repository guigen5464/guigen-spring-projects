package work.guigen.projects.xml.serializer.mybatis;

import work.guigen.projects.xml.serializer.BeanSerializer;

import java.util.List;

public class MybatisAttributeNewLineSerializer implements BeanSerializer {
    /**
     * 在原来的结果后面添加换行
     */
    @Override
    public String serialize(Object bean) {
        return "\n\t\t\t";
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return null;
    }

}
