package work.guigen.projects.dtd.mysql;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.io.Serializer;
import work.guigen.io.SimpleSerializable;
import work.guigen.projects.serializer.mysql.ColumnDefinitionSerializer;

@Data
@NoArgsConstructor
@Serializer(serializer = ColumnDefinitionSerializer.class)
//@Unstable
public class ColumnDefinition implements SimpleSerializable {
    /**
     * 示例:
     * <pre>
     *     varchar
     *     varchar(255)
     *     varchar(65535)
     *     bigint
     *     bigint(20)
     *     tinyint
     * </pre>
     * <p>
     * 后续可能改成Enum的返回方式
     */
    private String dataType;
    private Boolean notNull;
    private Boolean autoIncrement;
    /**
     * 因为定义中有好几种构建方式，后面可能会改成几个的构建方法
     */
    private Boolean primaryKey;
    /**
     * TODO to be done
     */
    private String defaultValue;

    public ColumnDefinition(String dataType) {
        this.dataType = dataType;
    }


}
