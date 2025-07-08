package work.guigen.projects.xml.mapper.package_bak;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonRootName("select")
//@XStreamAlias("select")
//@XStreamConverter(value = SimpleRawConverter.class, strings = {"content"})
public class Select implements SqlAction {
    //    @XStreamAsAttribute
    @JsonProperty
    public String id;
    //    @XStreamAsAttribute
    @JsonProperty
    public String resultMap;
    /**
     * sql语句
     */
    public String content;


}
