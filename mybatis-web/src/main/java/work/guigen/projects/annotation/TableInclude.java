package work.guigen.projects.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 类型默认转换的关系
 * <pre>
 * Long             bigint
 * Integer          bigint
 * String           varchar(255)
 * java.util.Date   timestamp
 * Boolean          tinyint
 * </pre>
 * <p>
 * 其他的类型以后有需要再加
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(value = {ElementType.FIELD})
public @interface TableInclude {
    /**
     * 是否是表格的id字段，默认为false。一个类中只能有一个字段的isId为true
     */
    boolean primaryKey() default false;

    boolean autoIncrement() default false;

    boolean notNull() default false;

    /**
     * 指定类型
     * TODO 暂时未使用
     * 如 varchar(255)
     * 后续可能改成Enum的返回方式
     */
    String dataType() default "";


    /**
     * 默认值
     */
    String defaultValue() default "";

}
