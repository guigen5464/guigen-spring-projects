package work.guigen.projects.util.mapper;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FieldResult {
    @JacksonXmlProperty(isAttribute = true)
    private String column;
    @JacksonXmlProperty(isAttribute = true)
    private String property;

}
