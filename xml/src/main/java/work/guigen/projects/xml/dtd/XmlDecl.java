package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.XmlDeclSerializer;

import java.io.Serializable;

@Data
@NoArgsConstructor
@Serializer(serializer = XmlDeclSerializer.class)
public class XmlDecl implements SimpleSerializable {
    private String version;
    private String encoding;

    public XmlDecl(String version, String encoding) {
        this.version = version;
        this.encoding = encoding;
    }

}
