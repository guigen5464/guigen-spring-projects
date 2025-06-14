package work.guigen.projects.util.mapper;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Builder;
import lombok.Data;
import work.guigen.projects.util.serializer.SqlActionSerializer;

@Data
@Builder
@JsonSerialize(using = SqlActionSerializer.class)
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
