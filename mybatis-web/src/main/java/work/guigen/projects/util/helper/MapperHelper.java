package work.guigen.projects.util.helper;


import work.guigen.projects.configuration.MapperSql;
import work.guigen.util.CaseUtils;

/**
 * 用来生成Mapper.xml文件的代码，不用再手动复制
 * <p>
 * 用了instance的方式，可以覆写原来的代码，后面继续使用MapperHelper.getInstance()的方式调用方法
 *
 * @author guigen5464
 * @since 1.0.0
 */
public class MapperHelper {

    public String create;

    /**
     * 根据实体类名生成表名。可以进行覆盖
     *
     * @return 默认生成的表名
     */
    public String getTableNameByEntity(Class<?> clazz) {
        return CaseUtils.camelToSnake(clazz.getSimpleName());
    }

    /**
     * 反序列化sql语句，转化成对象，主要是为了允许用户给的sql语句可以包含 &lt;where&gt;
     * 和 &lt;set&gt;。这样用户可以直接拷贝mapper文件内的代码。方便了调试、修改和迁移的过程
     *
     * @param sql mapper文件中的sql语句
     * @return 反序列后的对象
     */
    public MapperSql deserializeSql(String sql) {
//        String actionSql =
//        return XStreamHelper.getDefaultXStream().fromXML(sql);
        return null;
    }

    /**
     * 单例
     */
    private static MapperHelper instance;

    public static MapperHelper getInstance() {
        if (instance == null) {
            instance = new MapperHelper();
        }
        return instance;
    }

    public static void setInstance(MapperHelper mapperHelper) {
        instance = mapperHelper;
    }


}
