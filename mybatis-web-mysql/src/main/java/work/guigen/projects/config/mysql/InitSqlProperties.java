package work.guigen.projects.config.mysql;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InitSqlProperties {
    /**
     * 创建sql语句的时候，是否顺便创建执行sql语句的cmd文件
     * 注意： 这个只能在本地执行
     */
    private Boolean createExecuteCmd = false;
    private String databaseName = "";
    /**
     * 非常不建议在正式项目中将账号、密码放入代码中，可能有泄露风险
     */
    private String username = "xxx";
    /**
     * 非常不建议在正式项目中将账号、密码放入代码中，可能有泄露风险
     */
    private String passwd = "xxx";

}
