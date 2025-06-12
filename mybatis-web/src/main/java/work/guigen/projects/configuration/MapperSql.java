package work.guigen.projects.configuration;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;
import com.thoughtworks.xstream.converters.extended.ToAttributedValueConverter;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 不太好用，不如直接自己写converter（因为where里面可能还有if标签等等）
 */
@Data
@NoArgsConstructor
@XStreamAlias("mapper")
@XStreamConverter(value = ToAttributedValueConverter.class, strings = {"actionSql"})
public class MapperSql {
    private String actionSql;
    @XStreamAlias("set")
    private String setSql;
    @XStreamAlias("where")
    private String whereSql;

    public MapperSql(String actionSql, String setSql, String whereSql) {
        this.actionSql = actionSql;
        this.setSql = setSql;
        this.whereSql = whereSql;
    }

}
