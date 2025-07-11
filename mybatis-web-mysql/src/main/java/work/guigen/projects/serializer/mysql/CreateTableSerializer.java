package work.guigen.projects.serializer.mysql;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.dtd.mysql.CreateDefinition;
import work.guigen.projects.dtd.mysql.CreateTable;

import java.util.List;

public class CreateTableSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        CreateTable value = (CreateTable) bean;
        StringBuilder builder = new StringBuilder();
        builder.append("create table");
        if (value.getIfNotExists() != null && value.getIfNotExists()) {
            builder.append(" if not exists");
        }
        builder.append(" ").append(value.getTblName());
        builder.append("\n(\n");
        if (value.getCreateDefinitions() != null) {
            for (int i = 0; i < value.getCreateDefinitions().size(); i++) {
                CreateDefinition definition = value.getCreateDefinitions().get(i);
                builder.append(definition.serialize());
                if (i != value.getCreateDefinitions().size() - 1) {
                    builder.append(",\n");
                }
            }
        }
        builder.append("\n);");
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(CreateTable.class);
    }

}
