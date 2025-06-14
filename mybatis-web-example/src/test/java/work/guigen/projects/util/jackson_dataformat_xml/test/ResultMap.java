package work.guigen.projects.util.jackson_dataformat_xml.test;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonRootName("resultMap")
public class ResultMap {
    @JacksonXmlProperty(isAttribute = true)
    @JsonProperty("mapId")  // 内部属性名不同
    private String id;

    @JacksonXmlProperty(isAttribute = true)
    private String type;

    // 使用包装类解决冲突
    @JacksonXmlProperty(localName = "id")
    private IdWrapper idWrapper;

    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "result")
    private List<FieldMapping> resultFields;

    // 内部包装类
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class IdWrapper {
        @JacksonXmlProperty(isAttribute = true)
        private String column;

        @JacksonXmlProperty(isAttribute = true)
        private String property;
    }
}

