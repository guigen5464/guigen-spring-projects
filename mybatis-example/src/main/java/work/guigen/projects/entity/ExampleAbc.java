package work.guigen.projects.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.annotation.MapperExclude;
import work.guigen.projects.annotation.MapperInclude;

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
public class ExampleAbc {
    @MapperInclude(isId = true)
    private String id;
    @MapperExclude
    private String name;
    /**
     * 创建者id
     */
    @MapperExclude
    private Long creatorId;
    private Date createTime;
    private Date updateTime;

}
