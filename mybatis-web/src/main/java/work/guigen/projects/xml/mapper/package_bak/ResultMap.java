package work.guigen.projects.xml.mapper.package_bak;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonRootName("resultMap")
public class ResultMap {
    @JsonProperty("id")
    @JacksonXmlProperty(isAttribute = true, localName = "id")
    private String id;
    @JacksonXmlProperty(isAttribute = true)
    private String type;
    @JsonProperty("idResult")
    @JacksonXmlProperty(isAttribute = true, localName = "id2")
    private IdResult idResult;
    @JsonAlias(value = {"result"})
    private List<FieldResult> fieldResults;

}
