package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.ContentSerializer;

import java.util.ArrayList;
import java.util.List;

/**
 *
 */
@Data
@NoArgsConstructor
@Serializer(serializer = ContentSerializer.class)
public class Content {
    /**
     * charData后面再加，另外charData后面会改名字
     */
    // private String charData;
    private List<ContentElement> contentElements;

    public Content(List<ContentElement> contentElements) {
        this.contentElements = contentElements;
    }

    public void makeSureNotNullContentElements() {
        if (contentElements == null) {
            contentElements = new ArrayList<>();
        }
    }

}

