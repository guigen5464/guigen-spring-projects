package work.guigen.projects.configuration;

import lombok.Data;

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
