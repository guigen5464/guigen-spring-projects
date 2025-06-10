package work.guigen.projects.util.helper;

import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.configuration.MapperConfiguration;

public class SqlHelper {
    @Getter
    @Setter
    private MapperConfiguration mapperConfiguration = new MapperConfiguration();

    /**
     * 美化mapper文件中的 sql语句
     *
     * @param sql mapper文件中的sql语句
     * @return 美化后的sql语句
     */
    public String prettyPrintSql(String sql) {
        // 用户的sql为null时，不处理，为空字符串时会照常处理。
        if (sql != null && mapperConfiguration.mapperProperties().getPrettySqlFormat()) {
            // 前缀、后缀都加上换行，另外每一行前加上制表符
            String prefix = "\n\t";
            String suffix = "\n";
            return prefix + sql.replaceAll("\n", "\n\t") + suffix;
        }
        return sql;
    }

}
