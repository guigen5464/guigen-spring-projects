package work.guigen.projects.serializer.mysql;

import org.apache.commons.lang3.StringUtils;
import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.dtd.mysql.CreateDefinition;

import java.util.List;

public class CreateDefinitionSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        CreateDefinition value = (CreateDefinition) bean;
        StringBuilder builder = new StringBuilder();
        if (value.getColName() != null) {
            builder.append("\t")
                    .append(value.getColName());
            // 添加制表符，美观一些
            int colNameWidth = value.getColNameWidth();
            int tableNum = (colNameWidth + 3 - value.getColName().length()) / 4;
            if (tableNum > 0) {
                builder.append(StringUtils.repeat("\t", tableNum));
            } else {
                // 长度不够也会默认添加一个制表符
                builder.append("\t");
            }
        }
        if (value.getColumnDefinition() != null) {
            String serializeCode = serializeField(value.getColumnDefinition());
            if (serializeCode != null) {
                builder.append(serializeCode);
            }
        }
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(CreateDefinition.class);
    }

}
