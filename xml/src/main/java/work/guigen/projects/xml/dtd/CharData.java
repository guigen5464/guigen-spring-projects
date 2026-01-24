package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.io.Serializer;
import work.guigen.projects.xml.serializer.CharDataSerializer;

/**
 * CharData
 */
@Data
@NoArgsConstructor
@Serializer(serializer = CharDataSerializer.class)
public class CharData implements DepthAware {

    private String value;

    public CharData(String value) {
        this.value = value;
    }

    private int depth = 0;

}

