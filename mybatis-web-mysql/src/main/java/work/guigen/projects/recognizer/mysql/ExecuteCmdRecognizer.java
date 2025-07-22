package work.guigen.projects.recognizer.mysql;

import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.config.mysql.InitSqlProperties;
import work.guigen.recognizer.StringSerializableContainerRecognizer;

import java.util.Map;

public class ExecuteCmdRecognizer extends StringSerializableContainerRecognizer {
    @Getter
    @Setter
    private InitSqlProperties initSqlProperties = new InitSqlProperties();

    /**
     * 这里看以后要不要把创建sql名字这里提出来，使用new的方式不方便覆写。
     * 如果是本地变量的话，互相依赖又不太好
     */
    @Override
    public Map<String, String> getDefaultValueMap(Class<?> clazz) {
        return Map.of(
                "username", initSqlProperties.getUsername(),
                "passwd", initSqlProperties.getPasswd(),
                "dataBaseName", initSqlProperties.getDatabaseName(),
                "sqlFileName", new CreateTableSqlRecognizer().getCreateSqlFileShortName(clazz) + ".sql"
        );
    }

    @Override
    public String getFilePath(Class<?> clazz, String module, String codeRoot) {
        return getFilePathToCreate(clazz, module, codeRoot,
                cl -> null,
                cl -> new CreateTableSqlRecognizer().getCreateSqlFileShortName(cl) + ".cmd");
    }

    /**
     * 中文乱码，暂时不管了
     *
     * 安全建议：
     * 强烈建议不要在脚本中直接写密码，可以：
     * <p>
     * 使用 MySQL 的配置文件（如 my.cnf）
     * <p>
     * 或使用环境变量
     * <p>
     * 或运行脚本时手动输入密码
     */
    @Getter
    @Setter
    private String template = """
            chcp 65001
            rem 非常不建议在正式项目中将账号、密码写在代码中，有泄露风险
            mysql -u ${username} -p${passwd} ${dataBaseName} < ${sqlFileName};""";


}
