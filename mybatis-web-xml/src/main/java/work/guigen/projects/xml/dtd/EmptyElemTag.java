package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.EmptyElemTagSerializer;

import java.util.ArrayList;
import java.util.List;

/**
 *
 */
@Data
@NoArgsConstructor
@Serializer(serializer = EmptyElemTagSerializer.class)
public class EmptyElemTag {
    private String name;
    private List<Attribute> attributes;

    public EmptyElemTag(String name, List<Attribute> attributes) {
        this.name = name;
        this.attributes = attributes;
    }

    /**
     * 与STag合并一下？
     */
    public void makeSureNotNullAttributes() {
        if (attributes == null) {
            attributes = new ArrayList<>();
        }
    }

}

