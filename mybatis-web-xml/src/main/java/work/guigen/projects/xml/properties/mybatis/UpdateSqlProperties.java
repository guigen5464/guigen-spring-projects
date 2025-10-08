package work.guigen.projects.xml.properties.mybatis;

import lombok.Data;

/**
 * 后续可能改成spring properties可以注入的方式
 */
@Data
public class UpdateSqlProperties {
    private String updateSql = """
            insert into ${tableName}(${insertColumns})
            values (${insertValues})""";
    private String saveWithIdSql = """
            insert into ${tableName}(${insertColumns})
            values (${insertValues})""";

}
