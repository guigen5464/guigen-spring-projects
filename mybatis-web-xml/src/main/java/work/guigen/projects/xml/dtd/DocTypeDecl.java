package work.guigen.projects.xml.dtd;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.PrologSerializer;

@Data
@SuperBuilder
@NoArgsConstructor
@Serializer(serializer = PrologSerializer.class)
public class DocTypeDecl {
}
