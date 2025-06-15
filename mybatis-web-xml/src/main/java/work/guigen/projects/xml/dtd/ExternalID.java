package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.enumeration.ExternalIDType;
import work.guigen.projects.xml.serializer.ExternalIDSerializer;

/**
 *
 */
@Data
@SuperBuilder
@NoArgsConstructor
@Serializer(serializer = ExternalIDSerializer.class)
public class ExternalID {
    private ExternalIDType externalIDType;
    private String pubIdLiteral;
    private String systemLiteral;

}

