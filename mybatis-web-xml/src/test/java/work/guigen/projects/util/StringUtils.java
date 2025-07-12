package work.guigen.projects.util;

/**
 * 后续可能会放到
 */
public class StringUtils {
    /**
     * @param var       重复值
     * @param times     重复次数
     * @param delimiter 如果为null的话则不会插入分隔符
     */
    public static String repeat(String var, int times, String delimiter) {
        if (var == null) {
            throw new IllegalArgumentException("var 不能为空");
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < times; i++) {
            builder.append(var);
            if (delimiter != null && i < times - 1) {
                builder.append(delimiter);
            }
        }
        return builder.toString();
    }

}
