package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.io.Serializer;
import work.guigen.io.SimpleSerializable;
import work.guigen.projects.xml.serializer.PrologSerializer;

/**
 * 序言，开场白。 是xml文件开头的一部分。如
 * <pre>
 *      &lt;?xml version="1.0" encoding="UTF-8" ?>
 *      &lt;!DOCTYPE mapper
 *         PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
 *         "http://mybatis.org/dtd/mybatis-3-mapper.dtd">
 * </pre>
 */
@Data
@NoArgsConstructor
@Serializer(serializer = PrologSerializer.class)
public class Prolog implements SimpleSerializable {
    private XmlDecl xmlDecl;
    private DocTypeDecl docTypeDecl;

}
