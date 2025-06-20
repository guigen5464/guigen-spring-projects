package work.guigen.projects.xml.annotation.generator;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * 在用SerializerCodeGenerator生成serializer部分代码的时候，排除某个字段
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface GeneratorFieldExclude {

}
