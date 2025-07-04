package work.guigen.projects.xml.dtd.mybatis.attribute;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.Attribute;
import work.guigen.projects.xml.serializer.AttributeSerializer;
import work.guigen.projects.xml.serializer.mybatis.MybatisAttributeNewLineSerializer;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@Serializer(serializer = {MybatisAttributeNewLineSerializer.class, AttributeSerializer.class})
public class ParameterTypeAttribute extends Attribute {

    public ParameterTypeAttribute() {
        this(null);
    }

    /**
     * 序列化的时候默认换行。（添加了一个MybatisAttributeNewLineSerializer.class)
     */
    public ParameterTypeAttribute(String value) {
        super("parameterType", value);
    }

}
