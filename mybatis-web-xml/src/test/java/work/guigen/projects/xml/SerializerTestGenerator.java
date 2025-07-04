package work.guigen.projects.xml;

import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.util.PackageHelper;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.dtd.mybatis.InsertElem;
import work.guigen.projects.xml.generator.FileHelper;
import work.guigen.projects.xml.generator.GeneratorHelper;
import work.guigen.projects.xml.serializer.BeanSerializer;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 生成序列化测试类对应的代码
 * NOTE: 这个会覆盖原来的代码
 */
public class SerializerTestGenerator {
    public static void main(String[] args) {
        Class<?> clazz = InsertElem.class;
        boolean createObjectByHelper = false;
        new SerializerTestGenerator().generateClass(clazz, createObjectByHelper);
    }

    public void generateClass(Class<?> clazz, boolean createObjectByHelper) {
        String clazzSimpleName = clazz.getSimpleName();
        String clazzName = clazz.getName();
        // 处理serializer
        String serializerSimpleName = null;
        String importSerializersCode;
        Serializer serializer = clazz.getAnnotation(Serializer.class);
        if (serializer != null) {
            Class<? extends BeanSerializer>[] serializerClasses = serializer.serializer();
            List<String> importSerializers = Arrays.stream(serializerClasses).map(serializerClass -> "import " + serializerClass.getName() + ";").toList();
            importSerializersCode = String.join("\n", importSerializers);
            serializerSimpleName = getSerializerSimpleName(clazz);
        } else {
            serializerSimpleName = clazz.getSimpleName() + "Serializer";
            importSerializersCode = "";
        }

        String serializerTestSimpleName = clazzSimpleName + "SerializerTest";
        String serializerTestPackageName = new PackageHelper().getSerializerPackage(clazz, "dtd");
        String helperPackageName = new PackageHelper().getHelperPackage(clazz, "dtd");
        String helperSimpleName = clazzSimpleName + "Helper";

        Map<String, String> initialValueMap = Map.of(
                "clazzSimpleName", clazzSimpleName,
                "clazzName", clazzName,
                "serializerSimpleName", serializerSimpleName,
                "serializerTestSimpleName", serializerTestSimpleName,
                "serializerTestPackageName", serializerTestPackageName,
                "helperPackageName", helperPackageName,
                "helperSimpleName", helperSimpleName
        );

        // 部分实现代码根据是否由helper创建有所不同
        String importHelperCode = createObjectByHelper ?
                new StringSubstitutor(initialValueMap).replace(importHelperTemplate) : "";
        String createObjectCode = createObjectByHelper ?
                new StringSubstitutor(initialValueMap).replace(createObjectByHelperTemplate) :
                new StringSubstitutor(initialValueMap).replace(createObjectByNewTemplate);

        HashMap<String, String> valueMap = new HashMap<>(initialValueMap);
        valueMap.putAll(Map.of(
                "importHelperCode", importHelperCode,
                "importSerializersCode", importSerializersCode,
                "createObjectCode", createObjectCode
        ));
        String serializerFileCode = new StringSubstitutor(valueMap).replace(serializerTemplateCode);
        // 打印要生成的serializer文件的代码
//        System.out.println(serializerFileCode);


        String fileName = new GeneratorHelper().getFileName(serializerTestPackageName, serializerTestSimpleName, false);
        System.out.println(fileName);

        new FileHelper().createNewFile(fileName);
        new FileHelper().writeIntoFile(fileName, serializerFileCode);
    }

    public String getSerializerSimpleName(Class<?> clazz) {
        Serializer serializer = clazz.getAnnotation(Serializer.class);
        if (serializer != null && serializer.serializer() != null && serializer.serializer().length != 0) {
            return serializer.serializer()[0].getSimpleName();
        }
        return clazz.getSimpleName() + "Serializer";
    }

    public String serializerTemplateCode = """
            package ${serializerTestPackageName};

            import org.junit.jupiter.api.Test;
            import ${clazzName};
            ${importHelperCode}${importSerializersCode}
            public class ${serializerTestSimpleName} {
                @Test
                public void test() {
                    ${createObjectCode}
                    System.out.println(new ${serializerSimpleName}().serialize(value));
                }

            }
            """;

    public String importHelperTemplate = """
            import ${helperPackageName}.${helperSimpleName};
            """;
    public String createObjectByHelperTemplate = """
            ${clazzSimpleName} value = new ${helperSimpleName}().createDefault();""";

    public String createObjectByNewTemplate = """
            ${clazzSimpleName} value = new ${clazzSimpleName}();""";

}
