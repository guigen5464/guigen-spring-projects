package work.guigen.projects.xml;

import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.xml.dtd.DocTypeDecl;
import work.guigen.projects.xml.generator.FileHelper;
import work.guigen.projects.xml.generator.GeneratorHelper;

import java.util.Map;


/**
 * 生成序列化测试类对应的代码
 * NOTE: 这个会覆盖原来的代码
 */
public class SerializerTestGenerator {
    public static void main(String[] args) {
        Class<?> clazz = DocTypeDecl.class;
        new SerializerTestGenerator().generateClass(clazz);
    }

    public void generateClass(Class<?> clazz) {
        String clazzSimpleName = clazz.getSimpleName();

        String serializerTestPackageName = new GeneratorHelper().getSerializerPackage(clazz);
        String serializerSimpleName = clazzSimpleName + "Serializer";
        String serializerTestSimpleName = clazzSimpleName + "SerializerTest";
        String helperPackageName = new GeneratorHelper().getHelperPackage(clazz);
        String helperSimpleName = clazzSimpleName + "Helper";


        Map<String, String> valueMap = Map.of(
                "serializerSimpleName", serializerSimpleName,
                "serializerTestSimpleName", serializerTestSimpleName,
                "serializerTestPackageName", serializerTestPackageName,
                "helperPackageName", helperPackageName,
                "helperSimpleName", helperSimpleName
        );

        String serializerFileCode = new StringSubstitutor(valueMap).replace(serializerTemplateCode);
        // 打印要生成的serializer文件的代码
//        System.out.println(serializerFileCode);


        String fileName = new GeneratorHelper().getFileName(serializerTestPackageName, serializerTestSimpleName, false);
        System.out.println(fileName);

        new FileHelper().createNewFile(fileName);
        new FileHelper().writeIntoFile(fileName, serializerFileCode);

    }

    public String serializerTemplateCode = """
            package ${serializerTestPackageName};

            import org.junit.jupiter.api.Test;
            import ${helperPackageName}.${helperSimpleName};

            public class ${serializerTestSimpleName} {
                @Test
                public void test() {
                    System.out.println(new ${serializerSimpleName}().serialize(new ${helperSimpleName}().createDefault()));
                }

            }
            """;

}
