package work.guigen.projects.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.io.Serializer;
import work.guigen.io.SimpleSerializable;

import java.util.Date;

/**
 * 举例对象 Example
 *
 * @author guigen
 * @since 1.0.1
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExampleC implements SimpleSerializable {
    private String id;
    private String name;
    private Long creatorId;
    private Date createTime;
    private Date updateTime;

}
