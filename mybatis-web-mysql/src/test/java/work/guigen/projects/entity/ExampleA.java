package work.guigen.projects.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.annotation.MapperExclude;
import work.guigen.projects.annotation.TableClass;
import work.guigen.projects.annotation.TableInclude;

import java.util.Date;

/**
 * 举例对象 ExampleAbc
 *
 * @author guigen
 * @since 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableClass(tableName = "example_aaa")
public class ExampleA {
    @TableInclude(notNull = true, primaryKey = true, autoIncrement = true)
    private Long id;
    @TableInclude(dataType = "varchar(255)", notNull = true)
    private String name;
    /**
     * 创建者id
     */
    @MapperExclude
    private Long creatorId;
    @TableInclude(defaultValue = "now()")
    private Date createTime;
    //    @TableExclude
    private Date updateTime;

}
