package work.guigen.projects.dtd.mysql;

import lombok.Data;

import java.util.List;

/**
 * https://dev.mysql.com/doc/refman/8.4/en/create-table.html
 */
@Data
public class CreateTable {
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
