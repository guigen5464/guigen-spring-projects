package work.guigen.projects.recognizer.mysql;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.BooleanUtils;
import work.guigen.projects.config.mysql.InitSqlProperties;

public class InitSqlRecognizer {
    @Getter
    @Setter
    private String module;
    @Getter
    @Setter
    private String createTablePath = "src\\test\\resources\\sql-init";
    @Getter
    @Setter
    private String executeCreateTablePath = "src\\test\\resources\\sql-init";
    @Getter
    @Setter
    private InitSqlProperties initSqlProperties = new InitSqlProperties();
    @Getter
    @Setter
    private CreateTableSqlRecognizer createTableSqlRecognizer = new CreateTableSqlRecognizer();
    @Getter
    @Setter
    private ExecuteCmdRecognizer executeCmdRecognizer = new ExecuteCmdRecognizer();
    /**
     * 自动同步配置
     * 子组件同一个配置一般来说不应该和父组件同一个配置不同。还是取消了这个配置。
     */
//    @Getter
//    @Setter
//    private Boolean autoSyncProperties = true;

    public void createInitSql(Class<?> clazz) {
        createTableSqlRecognizer.createFile(clazz, module, createTablePath);
        if (BooleanUtils.isTrue(initSqlProperties.getCreateExecuteCmd())) {
//            if (autoSyncProperties) {
                executeCmdRecognizer.setInitSqlProperties(initSqlProperties);
//            }
            executeCmdRecognizer.createFile(clazz, module, executeCreateTablePath);
        }
    }

}
