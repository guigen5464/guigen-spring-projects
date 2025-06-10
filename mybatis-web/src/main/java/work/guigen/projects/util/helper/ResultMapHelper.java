package work.guigen.projects.util.helper;

import org.apache.commons.lang3.StringUtils;

public class ResultMapHelper {

    /**
     * 根据clazz获取resultMap名字
     */
    public String getResultMapName(Class<?> clazz) {
        return StringUtils.uncapitalize(clazz.getSimpleName()) + "ResultMap";
    }

}
