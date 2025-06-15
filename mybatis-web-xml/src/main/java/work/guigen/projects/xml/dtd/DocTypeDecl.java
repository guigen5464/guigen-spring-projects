package work.guigen.projects.xml.dtd;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import work.guigen.projects.xml.annotation.Serializer;
//import work.guigen.projects.xml.enumeration.ExternalID;
import work.guigen.projects.xml.serializer.PrologSerializer;

/**
 * xml定义
 * 示例（在视图模式下看不出来，先不改了，可以直接看源代码）
 * <pre>
 * <!DOCTYPE mapper
 *         PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
 *         "http://mybatis.org/dtd/mybatis-3-mapper.dtd">
 * </pre>
 */
@Data
@SuperBuilder
@NoArgsConstructor
@Serializer(serializer = PrologSerializer.class)
public class DocTypeDecl {
    private String name;
    /**
     * SYSTEM or PUBLIC
     */
//    private ExternalID externalID;
    /**
     * 暂时没用到
     */
    private IntSubset intSubset;

}
