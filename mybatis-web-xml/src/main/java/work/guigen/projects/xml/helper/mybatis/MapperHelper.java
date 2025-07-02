package work.guigen.projects.xml.helper.mybatis;

import work.guigen.util.CaseUtils;

public class MapperHelper {

    /**
     * 根据类获取默认的表格名称
     */
    public String getDefaultTableName(Class<?> clazz) {
        return CaseUtils.camelToSnake(clazz.getSimpleName());
    }

    public void checkClazzNotNull(Class<?> clazz) {
        if (clazz == null) {
            throw new IllegalArgumentException("clazz 不能为空");
        }
    }

}
