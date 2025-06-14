package work.guigen.projects.xml.annotation;


import work.guigen.projects.xml.serializer.BeanSerializer;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * 后面可以考虑把多个相关属性混在一起，改一下名字
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface Serializer {
    Class<? extends BeanSerializer<?>> serializer();

}
