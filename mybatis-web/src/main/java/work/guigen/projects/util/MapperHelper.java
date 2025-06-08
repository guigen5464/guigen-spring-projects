package work.guigen.projects.util;


/**
 * 用来生成Mapper.xml文件的代码，不用再手动复制
 *
 * @author guigen5464
 * @since 1.0.0
 */
public class MapperHelper {

    public String create;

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
