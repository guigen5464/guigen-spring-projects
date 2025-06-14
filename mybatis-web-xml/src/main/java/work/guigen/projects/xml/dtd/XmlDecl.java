package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.XmlDeclSerializer;

@Data
@SuperBuilder
@NoArgsConstructor
@Serializer(serializer = XmlDeclSerializer.class)
public class XmlDecl {
    private String version;
    private String encoding;

    public XmlDecl(String version, String encoding) {
        this.version = version;
        this.encoding = encoding;
    }

}
