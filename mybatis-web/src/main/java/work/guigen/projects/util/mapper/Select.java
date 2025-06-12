package work.guigen.projects.util.mapper;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;
import com.thoughtworks.xstream.annotations.XStreamConverter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@XStreamAlias("select")
//@XStreamConverter(value = SimpleRawConverter.class, strings = {"content"})
//@XStreamConverter(value = SimpleRawConverter.class)
public class Select {
    @XStreamAsAttribute
    private String id;
    @XStreamAsAttribute
    private String resultMap;
    /**
     * insert的sql语句
     */
    private String content;
}
