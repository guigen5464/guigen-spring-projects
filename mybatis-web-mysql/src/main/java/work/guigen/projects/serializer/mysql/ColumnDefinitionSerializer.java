package work.guigen.projects.serializer.mysql;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.dtd.mysql.ColumnDefinition;

import java.util.List;

public class ColumnDefinitionSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        ColumnDefinition value = (ColumnDefinition) bean;
        StringBuilder builder = new StringBuilder();
        builder.append(value.getDataType());
//        if(value.getNotNull())
        return null;
    }


    @Override
    public List<Class<?>> getSupportedClasses() {
        return null;
    }

}
