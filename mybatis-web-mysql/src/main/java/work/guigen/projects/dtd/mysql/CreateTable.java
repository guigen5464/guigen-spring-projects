package work.guigen.projects.dtd.mysql;

import lombok.Data;
import work.guigen.io.Serializer;
import work.guigen.io.SimpleSerializable;
import work.guigen.projects.serializer.mysql.CreateTableSerializer;

import java.util.List;

/**
 * <a href="https://dev.mysql.com/doc/refman/8.4/en/create-table.html">...</a>
 */
@Data
@Serializer(serializer = CreateTableSerializer.class)
public class CreateTable implements SimpleSerializable {
    /**
     * 是否存在
     */
    private Boolean ifNotExists;
    /**
     * 表格名字
     */
    private String tblName;
    /**
     * 创建定义
     */
    private List<CreateDefinition> createDefinitions;

}
