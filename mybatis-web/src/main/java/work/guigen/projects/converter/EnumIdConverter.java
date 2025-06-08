package work.guigen.projects.converter;


import work.guigen.projects.enumeration.BaseEnum;

/**
 * id和enum之间互相转换。
 * 该类暂时不稳定，可能会修改已有方法
 *
 * @author guigen5464
 * @since 1.0.0
 */
public interface EnumIdConverter<T extends Enum<T> & BaseEnum> {
    /**
     * 根据枚举获取id
     */
    default Integer getIdFromEnum(T t) {
        return t.getId();
    }

    /**
     * 根据id获取枚举。
     * 如果不存在。返回默认值。默认值正常为null。
     */
    default T getEnumFromId(Integer id) {
        if (id == null) {
            return null;
        }
        for (T enumConstant : getEnumValues()) {
            if (id.equals(enumConstant.getId())) {
                return enumConstant;
            }
        }
        return getDefault();
    }

    /**
     * 返回默认值
     */
    default T getDefault() {
        return null;
    }

    /**
     * 获取枚举的values
     */
    T[] getEnumValues();

}
