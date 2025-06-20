package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.STagSerializer;

import java.util.ArrayList;
import java.util.List;

/**
 *
 */
@Data
@NoArgsConstructor
@Serializer(serializer = STagSerializer.class)
public class STag {
    private String name;
    private List<Attribute> attributes;

    public STag(String name, List<Attribute> attributes) {
        this.name = name;
        this.attributes = attributes;
    }

    /**
     * 与EmptyElemTag合并一下？
     */
    public void makeSureNotNullAttributes() {
        if (attributes == null) {
            attributes = new ArrayList<>();
        }
    }

}

