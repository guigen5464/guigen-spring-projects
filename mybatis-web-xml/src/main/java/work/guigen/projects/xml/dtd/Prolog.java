package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.PrologSerializer;

/**
 * 序言，开场白。 是xml文件开头的一部分。如
 * <pre>
 *      <?xml version="1.0" encoding="UTF-8" ?>
 *      <!DOCTYPE mapper
 *         PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
 *         "http://mybatis.org/dtd/mybatis-3-mapper.dtd">
 * </pre>
 */
@Data
@SuperBuilder
@NoArgsConstructor
@Serializer(serializer = PrologSerializer.class)
//@AllArgsConstructor
public class Prolog {
    private XmlDecl xmlDecl;
    private DocTypeDecl docTypeDecl;

}
