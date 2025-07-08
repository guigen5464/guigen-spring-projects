package work.guigen.projects.xml.mapper.package_bak;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
//@XStreamAlias("mapper")
public class Mapper {
    //    @XStreamAsAttribute
    private String namespace;
    //    @XStreamAlias("resultMap")
    private ResultMap resultMap;

}
