package work.guigen.projects.xml;

import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.xml.generator.FileHelper;
import work.guigen.projects.xml.generator.GeneratorHelper;

import java.util.Arrays;
import java.util.Map;

/**
 * 生成dtd类对应的代码
 * NOTE: 这个会覆盖原来的代码
 */
public class DtdClassGenerator {
    public static void main(String[] args) {
        // parameter to modify
        String clazzSimpleName = "PubIdLiteral";
        String packageName = "work.guigen.projects.xml.dtd";
        String comment = """
                /**
                 *
                 */""";
//        String comment = """
//                /**
//                 * (markupdecl | DeclSep)*
//                 */""";
        new DtdClassGenerator().generateClass(clazzSimpleName, packageName, comment);
    }

    public void generateClass(String clazzSimpleName, String packageName, String comment) {
        String[] splitPackageName = packageName.split("\\.");

        String[] splitSerializerPackageName = Arrays.copyOf(splitPackageName, splitPackageName.length);
        splitSerializerPackageName[splitSerializerPackageName.length - 1] = "serializer";
        String serializerSimpleName = clazzSimpleName + "Serializer";
        String serializerPackageName = String.join(".", splitSerializerPackageName);

        Map<String, String> valueMap = Map.of(
                "clazzSimpleName", clazzSimpleName,
                "serializerSimpleName", serializerSimpleName,
                "serializerPackageName", serializerPackageName,
                "comment", comment
        );
        String fileCode = new StringSubstitutor(valueMap).replace(dtdTemplateCode);
        // 打印要生成的serializer文件的代码
//        System.out.println(fileCode);

        String fileName = new GeneratorHelper().getFileName(packageName, clazzSimpleName, true);
        System.out.println(fileName);

        new FileHelper().createNewFile(fileName);
        new FileHelper().writeIntoFile(fileName, fileCode);

    }

    public String dtdTemplateCode = """
            package work.guigen.projects.xml.dtd;
             
            import lombok.Data;
            import lombok.NoArgsConstructor;
            import lombok.experimental.SuperBuilder;
            import work.guigen.projects.xml.annotation.Serializer;
            // import ${serializerPackageName}.${serializerSimpleName};
                        
            ${comment}
            @Data
            @SuperBuilder
            @NoArgsConstructor
            // @Serializer(serializer = ${serializerSimpleName}.class)
            public class ${clazzSimpleName} {
            }
             
            """;


}
