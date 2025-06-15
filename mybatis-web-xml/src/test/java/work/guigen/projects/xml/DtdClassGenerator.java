package work.guigen.projects.xml;

import io.micrometer.common.util.StringUtils;
import org.apache.commons.text.StringSubstitutor;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/**
 * 生成dtd类对应的代码
 * NOTE: 这个会覆盖原来的代码
 */
public class DtdClassGenerator {
    public static void main(String[] args) {
        // parameter to modify
        String clazzSimpleName = "IntSubset";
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


        String fileName = getFileName(packageName, clazzSimpleName);
        System.out.println(fileName);
        File file = new File(fileName);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        try (FileWriter fileWriter = new FileWriter(fileName)) {
            fileWriter.write(fileCode);
            fileWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取serializer文件的相对（项目的）地址
     */
    public String getFileName(String packageName, String clazzSimpleName) {
        // 获取当前项目的绝对路径
        File file = new File("");
        System.out.println(file.getAbsolutePath());

        StringBuilder builder = new StringBuilder(file.getAbsolutePath()).append(pathSplitter);
        // 拼接模块
        if (StringUtils.isNotEmpty(module)) {
            builder.append(module).append(pathSplitter);
        }
        builder.append("src").append(pathSplitter)
                .append("main").append(pathSplitter)
                .append("java").append(pathSplitter);
        // 拼接文件夹和类名
        builder.append(packageName.replaceAll("\\.", "\\\\"))
                .append("\\")
                .append(clazzSimpleName)
                .append(".java");
        return builder.toString();
    }


    public String module = "mybatis-web-xml";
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

    /**
     * windows用"\"作为文件路径的划分符
     */
    public String pathSplitter = "\\";

}
