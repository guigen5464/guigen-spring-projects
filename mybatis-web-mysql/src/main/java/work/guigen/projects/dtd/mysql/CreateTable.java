package work.guigen.projects.dtd.mysql;

import lombok.Data;
import work.guigen.io.DefaultBeanSerializer;
import work.guigen.io.Serializer;
import work.guigen.io.SimpleSerializable;

import java.util.List;

/**
 * https://dev.mysql.com/doc/refman/8.4/en/create-table.html
 */
@Data
@Serializer(serializer = DefaultBeanSerializer.class)
public class CreateTable implements SimpleSerializable {
    /**
     * 是否存在
     */
    private Boolean ifNotExist;
    /**
     * 表格名字
     */
    private String tblName;
    /**
     * 创建定义
     */
    private List<CreateDefinition> createDefinitions;

}
