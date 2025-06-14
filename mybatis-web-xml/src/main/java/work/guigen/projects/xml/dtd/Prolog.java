package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.PrologSerializer;

/**
 * 序言，开场白。 是xml文件开头的一部分。如
 * <pre>
 *     <?xml version="1.0" encoding="UTF-8" ?>
 * </pre>
 */
@Data
@SuperBuilder
@NoArgsConstructor
@Serializer(serializer = PrologSerializer.class)
//@AllArgsConstructor
public class Prolog {
    private String version;
    private String encoding;

    public Prolog(String version, String encoding) {
        this.version = version;
        this.encoding = encoding;
    }

}
