package work.guigen.projects.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value = ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface TableClass {
    /**
     * 是否只添加显式包含的字段。
     * 默认情况下为false，即字段都包含。
     */
    boolean onlyExplicitlyIncluded() default false;

    String tableName();

    /**
     * 默认为true。如果类上不存在注解的话，也是默认为true
     */
    boolean ifNotExists() default true;

}
