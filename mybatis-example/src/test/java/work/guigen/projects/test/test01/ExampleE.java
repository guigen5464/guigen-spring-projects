package work.guigen.projects.test.test01;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
public class ExampleE {
    private String id;
    private String name;
    /**
     * 创建者id
     */
    private Long creatorId;
    private Date createTime;
    private Date updateTime;
}
