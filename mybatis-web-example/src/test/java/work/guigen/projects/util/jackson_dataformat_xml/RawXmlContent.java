package work.guigen.projects.util.jackson_dataformat_xml;

import com.fasterxml.jackson.annotation.JsonRawValue;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonSerialize(using = RawXmlSerializer.class)
public class RawXmlContent {
    @JsonRawValue
    private String value;
    @JacksonXmlProperty
    private String id = "find";
    @JacksonXmlProperty
    private String resultMap = "userMap";

    public RawXmlContent(String value) {
        this.value = value;
    }

}
