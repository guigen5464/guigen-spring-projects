package work.guigen.projects.util.jackson_dataformat_xml.test;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
class FieldMapping {
    @JacksonXmlProperty(isAttribute = true)
    private String column;

    @JacksonXmlProperty(isAttribute = true)
    private String property;
}