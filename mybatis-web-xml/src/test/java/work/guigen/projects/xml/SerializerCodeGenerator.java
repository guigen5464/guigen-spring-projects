package work.guigen.projects.xml;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.xml.dtd.ExternalID;

import java.lang.reflect.Field;
import java.util.Map;

/**
 * 用来生成某个类的serializer的部分代码
 */
public class SerializerCodeGenerator {

    public static void main(String[] args) {
        // param to modify
        Class<?> clazz = ExternalID.class;
        new SerializerCodeGenerator().generateSerializerCode(clazz);
    }

    public void generateSerializerCode(Class<?> clazz) {
        for (Field declaredField : clazz.getDeclaredFields()) {
            String getMethodName = getGetterName(declaredField);
            String appendAttributeCode = new StringSubstitutor(
                    Map.of(
                            "fieldName", declaredField.getName(),
                            "getMethodName", getMethodName
                    )
            ).replace(appendAttributeTemplate);
            System.out.println(appendAttributeCode);
        }
    }

    public String appendAttributeTemplate = """
            if (value.${getMethodName}() != null) {
                builder.append(" ${fieldName}=\\"")
                    .append(value.${getMethodName}())
                    .append("\\"");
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
