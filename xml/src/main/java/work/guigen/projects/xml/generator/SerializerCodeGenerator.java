package work.guigen.projects.xml.generator;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.annotation.Unstable;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.annotation.generator.GeneratorFieldExclude;

import java.lang.reflect.Field;
import java.util.Map;

/**
 * 用来生成某个类的serializer的部分代码
 * NOTE: 这个会覆盖原来的代码
 * NOTE: 这个类主要用于方便生成代码。代码容易变动
 */
@Unstable
public class SerializerCodeGenerator {

    public void generateSerializerCode(Class<?> clazz) {
        for (Field declaredField : clazz.getDeclaredFields()) {
            // 存在 GeneratorFieldExclude 注解，则不生成该字段对应的代码
            if (!declaredField.isAnnotationPresent(GeneratorFieldExclude.class)) {
                String getMethodName = getGetterName(declaredField);
                Map<String, String> valueMap = Map.of(
                        "fieldName", declaredField.getName(),
                        "getMethodName", getMethodName
                );

                // 判断是否字段是否包含自定义的serializer，如果包含的话，使用serializeField处理
                Serializer serializer = declaredField.getType().getAnnotation(Serializer.class);
                if (serializer != null && serializer.serializer() != null) {
                    System.out.println(new StringSubstitutor(valueMap).replace(customFieldSerializerTemplate));

                } else {
                    System.out.println(new StringSubstitutor(valueMap).replace(appendAttributeTemplate));
                }
            }
        }
    }

    public String appendAttributeTemplate = """
            if (value.${getMethodName}() != null) {
                builder.append(" ${fieldName}=\\"")
                    .append(value.${getMethodName}())
                    .append("\\"");
            }""";
    public String customFieldSerializerTemplate = """
            if (value.${getMethodName}() != null) {
                String serializeCode = serializeField(value.${getMethodName}());
                if (serializeCode != null) {
                    builder.append(serializeCode);
                }
            }""";

    public String getGetterName(Field field) {
        String fieldName = field.getName();
        String capitalizedFieldName = StringUtils.capitalize(fieldName);
        if (boolean.class == field.getType()) {
            return "is" + capitalizedFieldName;
        } else {
            return "get" + capitalizedFieldName;
        }
    }

}
