package work.guigen.projects.serializer.mysql;

import org.apache.commons.lang3.StringUtils;
import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.dtd.mysql.ColumnDefinition;

import java.util.List;

public class ColumnDefinitionSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        ColumnDefinition value = (ColumnDefinition) bean;
        StringBuilder builder = new StringBuilder();
        if (value.getDataType() != null) {
            builder.append(" ")
                    .append(value.getDataType());
        }
        if (value.getNotNull() != null && value.getNotNull()) {
            builder.append(" not null");
        }
        if (value.getPrimaryKey() != null && value.getPrimaryKey()) {
            builder.append(" primary key");
        }
        if (value.getAutoIncrement() != null && value.getAutoIncrement()) {
            builder.append(" auto_increment");
        }
        if (StringUtils.isNotBlank(value.getDefaultValue())) {
            builder.append(" default ")
                    .append(value.getDefaultValue());
        }
        return builder.toString();
    }


    @Override
    public List<Class<?>> getSupportedClasses() {
        return null;
    }

}
