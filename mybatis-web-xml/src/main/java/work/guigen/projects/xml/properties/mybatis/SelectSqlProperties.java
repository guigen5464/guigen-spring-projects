package work.guigen.projects.xml.properties.mybatis;

import lombok.Data;
import work.guigen.projects.configuration.MapperSql;

/**
 * 后续可能改成spring properties可以注入的方式
 */
@Data
public class SelectSqlProperties {
    private String findSql = """
            select *
            from ${tableName}""";
    private String getOneSql = """
            select *
            from ${tableName}
            <where>
                id = #{id}
            </where>""";
    /**
     * ?
     */
    private MapperSql updateTest = new MapperSql();


}
