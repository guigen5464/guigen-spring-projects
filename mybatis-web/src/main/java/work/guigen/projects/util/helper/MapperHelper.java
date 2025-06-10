package work.guigen.projects.util.helper;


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
