package work.guigen.projects.util;

public class SqlUtils {

    /**
     * TODO 我这里需要写一个可以把一整段文本中的变量从大写蛇形命名法转换成驼峰命名法的工具类
     */
    public static String NEW_LINE_STR = "\n";
    public static String TAB_STR = "\t";

    /**
     * 在sql语句每一行之间添加制表符
     * 如果字符串内包含换行的话应该也会被修改，虽然很少出现这种情况，但不太推荐使用这种
     * 除非第二种方式逻辑更复杂，容易出错
     *
     * @param value 原来的sql语句
     * @return 美化后的sql语句
     */
    @Deprecated
    public String addTableBetweenLines2(String value) {
        if (value == null) {
            return null;
        }
        return value.replaceAll(NEW_LINE_STR, NEW_LINE_STR + TAB_STR);
    }

}
