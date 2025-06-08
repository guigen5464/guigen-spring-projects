package work.guigen.projects.util.mapper;

import com.thoughtworks.xstream.annotations.XStreamAsAttribute;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IdResult {
    @XStreamAsAttribute
    private String column;
    @XStreamAsAttribute
    private String property;

}
