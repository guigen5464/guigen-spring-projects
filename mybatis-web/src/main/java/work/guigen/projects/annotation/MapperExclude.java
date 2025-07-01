package work.guigen.projects.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 打算复用lombok中include和exclude的逻辑
 * 1. 默认情况下都包含（无注解）
 * 2. 包含exclude则排除（无论是否包含include，exclude的优先级更高）
 * 3. 如果类上（非字段）存在include注解，并且有类似onlyExplicitlyIncluded（只展示显示包含的字段）的变量
 *    则只包含有include的变量
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(value = {ElementType.FIELD})
public @interface MapperExclude {

}
