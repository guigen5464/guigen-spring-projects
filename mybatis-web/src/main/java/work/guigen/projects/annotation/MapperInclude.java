package work.guigen.projects.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 包含单个字段。
 * 如果一个类的字段包含@MapperInclude，则生成xml字段的时候，
 * 只有@MapperInclude生效，即只包含有@MapperInclude的字段。
 * 如果一个类的字段不包含@MapperInclude，但是包括@MapperExclude，则生成xml字段的时候，
 * 只有@MapperExclude生效，即只包含没有@MapperExclude的字段。
 * 如果都不包含，则生成的xml文件不包含任何字段
 * 注：MapperId单独处理id字段
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(value = {ElementType.FIELD})
public @interface MapperInclude {

}
