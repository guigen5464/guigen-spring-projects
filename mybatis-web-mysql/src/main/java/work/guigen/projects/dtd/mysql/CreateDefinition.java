package work.guigen.projects.dtd.mysql;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.io.Serializer;
import work.guigen.io.SimpleSerializable;
import work.guigen.projects.serializer.mysql.CreateDefinitionSerializer;

@Data
@NoArgsConstructor
@Serializer(serializer = CreateDefinitionSerializer.class)
public class CreateDefinition implements SimpleSerializable {
    private String colName;
    private ColumnDefinition columnDefinition;

    public CreateDefinition(String colName) {
        this.colName = colName;
    }

    public CreateDefinition(String colName, ColumnDefinition columnDefinition) {
        this.colName = colName;
        this.columnDefinition = columnDefinition;
    }

    /**
     * 生成创建表格sql语句中，表名的默认长度（最短长度，包含空格等）
     */
    private Integer colNameWidth = 12;

}
