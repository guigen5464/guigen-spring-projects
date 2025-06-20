package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.enumeration.ExternalIDType;
import work.guigen.projects.xml.serializer.ExternalIDSerializer;

/**
 *
 */
@Data
@NoArgsConstructor
@Serializer(serializer = ExternalIDSerializer.class)
public class ExternalID {
    private ExternalIDType externalIDType;
    private String pubIdLiteral;
    private String systemLiteral;

}

