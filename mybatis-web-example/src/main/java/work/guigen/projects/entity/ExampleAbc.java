package work.guigen.projects.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.annotation.MapperId;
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
    @MapperId
    private String id;
//    @MapperInclude
    private String name;
    /**
     * 创建者id
     */
//    @MapperInclude
    private Long creatorId;
    @MapperInclude
    private Date createTime;
    @MapperInclude
    private Date updateTime;

}
