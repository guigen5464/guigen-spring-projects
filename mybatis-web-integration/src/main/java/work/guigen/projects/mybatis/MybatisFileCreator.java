package work.guigen.projects.mybatis;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import work.guigen.projects.java.recognizer.mybatis.WebClassRecognizer;
import work.guigen.projects.recognizer.mysql.InitSqlRecognizer;
import work.guigen.projects.xml.recognizer.mybatis.XmlRecognizer;

@NoArgsConstructor
public class MybatisFileCreator {
    @Getter
    @Setter
    private String module;
    @Getter
    @Setter
    private String codeRoot = "src\\main\\java";
    @Getter
    @Setter
    private String mapperRoot = "src\\main\\resources\\mapper";
    @Getter
    @Setter
    private String sqlRoot = "src\\test\\resources\\sql-init";
    @Getter
    @Setter
    private WebClassRecognizer webClassRecognizer = new WebClassRecognizer();
    @Getter
    @Setter
    private XmlRecognizer xmlRecognizer = new XmlRecognizer();
    @Getter
    @Setter
    private InitSqlRecognizer initSqlRecognizer = new InitSqlRecognizer();

    public MybatisFileCreator(String module) {
        this.module = module;
    }

    public void createAllWebFiles(Class<?> clazz) {
        createInitMysql(clazz);
        createMybatisMapperFile(clazz);
        createJavaWebFile(clazz);
    }

    /**
     * 创建java web相关的class。包括dao，service，serviceImpl，controller等
     */
    public void createJavaWebFile(Class<?> clazz) {
        webClassRecognizer.createWebFiles(clazz, module, codeRoot);
    }

    public void createMybatisMapperFile(Class<?> clazz) {
        xmlRecognizer.createFile(clazz, module, mapperRoot);
    }

    public void createInitMysql(Class<?> clazz) {
        initSqlRecognizer.setModule(module);
        initSqlRecognizer.setCreateTablePath(sqlRoot);
        initSqlRecognizer.setExecuteCreateTablePath(sqlRoot);
        initSqlRecognizer.createInitSql(clazz);
    }


}
