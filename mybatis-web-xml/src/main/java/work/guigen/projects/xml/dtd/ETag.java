package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.ETagSerializer;

/**
 *
 */
@Data
@NoArgsConstructor
@Serializer(serializer = ETagSerializer.class)
public class ETag {
    private String name;

    public ETag(String name) {
        this.name = name;
    }

}
