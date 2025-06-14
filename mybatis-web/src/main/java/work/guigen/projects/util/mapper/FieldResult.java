package work.guigen.projects.util.mapper;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
//@XStreamAlias("result")
public class FieldResult {
    //    @XStreamAsAttribute
    private String column;
    //    @XStreamAsAttribute
    private String property;

}
