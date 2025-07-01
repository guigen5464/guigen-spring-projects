package work.guigen.projects.configuration;

import lombok.Data;

/**
 * 后续可能改成spring properties可以注入的方式
 */
@Data
public class InsertSqlProperties {
    private String saveSql = """
            insert into ${tableName}(name, username, email, passwd, source_type)
            values (#{e.name}, #{e.username}, #{e.email}, #{e.passwd}, #{e.sourceType})""";
//    private MapperSql updateTest = new MapperSql();


}
