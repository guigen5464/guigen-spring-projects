package work.guigen.projects.util.mapper;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@XStreamAlias("mapper")
public class Mapper {
    @XStreamAsAttribute
    private String namespace;
    @XStreamAlias("resultMap")
    private ResultMap resultMap;

}
