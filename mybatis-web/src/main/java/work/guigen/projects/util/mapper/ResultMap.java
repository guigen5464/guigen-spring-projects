package work.guigen.projects.util.mapper;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
//@XStreamAlias("resultMap")
public class ResultMap {
    //    @XStreamAsAttribute
    private String id;
    //    @XStreamAsAttribute
    private String type;

    //    @XStreamAlias("id")
    private IdResult idResult;
    //    @XStreamImplicit
    private List<FieldResult> fieldResults;

}
