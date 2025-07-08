package work.guigen.projects.xml;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.xml.generator.FileHelper;
import work.guigen.projects.xml.generator.GeneratorHelper;

import java.util.Arrays;
import java.util.Map;

/**
 * 生成dtd类对应的代码
 * NOTE: 这个会覆盖原来的代码
 */
public class   DtdClassGenerator {
    public static void main(String[] args) {
        // parameter to modify
        String clazzSimpleName = StringUtils.capitalize("ResultField") + "Elem";
        boolean isMybatis = true;
//        String clazzSimpleName = "CharData";
//        boolean isMybatis = false;
        String comment = """
                /**
                 *
                 */""";
        String packageName = isMybatis ? "work.guigen.projects.xml.dtd.mybatis" : "work.guigen.projects.xml.dtd";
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
                "packageName", packageName,
                "serializerSimpleName", serializerSimpleName,
                "serializerPackageName", serializerPackageName,
                "comment", comment
        );
        String fileCode = new StringSubstitutor(valueMap).replace(templateCode);
        // 打印要生成的serializer文件的代码
//        System.out.println(fileCode);

        String fileName = new GeneratorHelper().getFileName(packageName, clazzSimpleName, true);
        System.out.println(fileName);

        new FileHelper().createNewFile(fileName);
        new FileHelper().writeIntoFile(fileName, fileCode);

    }

    public String templateCode = """
            package ${packageName};
             
            import lombok.Data;
            import lombok.NoArgsConstructor;
            import work.guigen.projects.xml.annotation.Serializer;
            //import ${serializerPackageName}.${serializerSimpleName};
                        
            ${comment}
            @Data
            @NoArgsConstructor
            //@Serializer(serializer = ${serializerSimpleName}.class)
            public class ${clazzSimpleName} {
            }
             
            """;


}
