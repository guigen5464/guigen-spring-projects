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
//            String prefix = "\n\t";
//            String suffix = "\n";
//            return prefix + sql.replaceAll("\n", "\n\t") + suffix;
            return sql.replaceAll("\n", "\n\t");
//            return sql;
        }
        return sql;
    }


    /**
     * 在sql语句每一行之间添加制表符
     * 字符串内包含的 "\n" 被替换为 "\n\t"
     *
     * @param value 原来的sql语句
     * @return 美化后的sql语句
     */
    public String addTableBetweenLines(String value) {
        if (value == null) {
            return null;
        }
        // 替换规则，进入单引号或者进入双引号不进行替换，退出后才进行替换
        // 如果有"\"转义，则不算退出。
        // 单引号内包含的双引号也不算进入或退出
//        String newLineAndTabStr = NEW_LINE_STR + TAB_STR;
        char[] originalChars = value.toCharArray();
        char[] resultChars = new char[originalChars.length * 2];
        int i;
        int j = 0;
        boolean enterString = false;
        char enterStringChar = 0;
        for (i = 0; i < originalChars.length; i++) {
            // 如果未进入字符串，需要判断是不是进入了字符串
            char c = originalChars[i];
            resultChars[j] = c;
            j++;
            if (!enterString) {
                if ('"' == c || '\'' == c) {
                    enterString = true;
                    enterStringChar = c;
                } else if ('\n' == c) {
                    // 如果是换行符，则附加一个制表符
                    // 只有在未进入字符串的时候才进行这个判断
                    resultChars[j] = '\t';
                    j++;
                }
            } else {
                if (c == '\\') {
                    // 如果是转义符的话，则直接跳过，并且下一个也不判断是不是进入或者退出了字符串
                    // 并且复制了下一个字符串
                    i++;
                    resultChars[j] = originalChars[i];
                    j++;
                } else if (c == enterStringChar) {
                    enterString = false;
                    enterStringChar = 0;
                }
            }
        }
        return new String(resultChars, 0, j);
    }


}
