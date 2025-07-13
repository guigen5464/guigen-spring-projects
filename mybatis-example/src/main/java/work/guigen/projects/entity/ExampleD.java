package work.guigen.projects.entity;

import lombok.Data;
import work.guigen.projects.annotation.MapperExclude;
import work.guigen.projects.annotation.TableExclude;
import work.guigen.projects.annotation.TableInclude;

import java.util.Date;

@Data
public class ExampleD {
    @TableInclude(primaryKey = true, autoIncrement = true, notNull = true)
    private Long id;
    @TableInclude(notNull = true, dataType = "varchar(80)")
    private String name;
    private Integer age;
    @TableInclude(defaultValue = "now()")
    private Date createTime;

    @MapperExclude
    @TableExclude
    private int level;

}
