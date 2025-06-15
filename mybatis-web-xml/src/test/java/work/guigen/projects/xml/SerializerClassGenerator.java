package work.guigen.projects.xml;

import io.micrometer.common.util.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.xml.dtd.DocTypeDecl;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/**
 * 生成序列化类对应的代码
 * NOTE: 这个会覆盖原来的代码
 */
public class SerializerClassGenerator {
    public static void main(String[] args) {
        new SerializerClassGenerator().generateSerializerClass();
    }

    public void generateSerializerClass() {
        Class<?> clazz = DocTypeDecl.class;
//        System.out.println(clazz.getName());
        String clazzName = clazz.getName();
        String[] splitClazzName = clazzName.split("\\.");
        String clazzSimpleName = splitClazzName[splitClazzName.length - 1];

        String[] splitSerializerPackageName = Arrays.copyOf(splitClazzName, splitClazzName.length - 1);
        splitSerializerPackageName[splitSerializerPackageName.length - 1] = "serializer";
        String serializerSimpleName = clazzSimpleName + "Serializer";
        String serializerPackageName = String.join(".", splitSerializerPackageName);
//        String serializerName = serializerPackageName + "." + serializerSimpleName;
        String otherCode = "";
//        System.out.println(serializerPackageName);
//        System.out.println(serializerSimpleName);
//        System.out.println(serializerName);

        Map<String, String> valueMap = Map.of(
                "clazzName", clazzName,
                "clazzSimpleName", clazzSimpleName,
                "serializerSimpleName", serializerSimpleName,
                "serializerPackageName", serializerPackageName,
                "otherCode", otherCode
        );
        String serializerFileCode = new StringSubstitutor(valueMap).replace(serializerTemplateCode);
        // 打印要生成的serializer文件的代码
//        System.out.println(serializerFileCode);


        String serializerFileName = getSerializerFileName(serializerPackageName, serializerSimpleName);
        System.out.println(serializerFileName);
        File serializerFile = new File(serializerFileName);
        if (!serializerFile.exists()) {
            try {
                serializerFile.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        try (FileWriter fileWriter = new FileWriter(serializerFileName)) {
            fileWriter.write(serializerFileCode);
            fileWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取serializer文件的相对（项目的）地址
     */
    public String getSerializerFileName(String serializerPackageName, String serializerSimpleName) {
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
        builder.append(serializerPackageName.replaceAll("\\.", "\\\\"))
                .append("\\")
                .append(serializerSimpleName)
                .append(".java");
        return builder.toString();
    }


    public String module = "mybatis-web-xml";
    public String serializerTemplateCode = """
            package ${serializerPackageName};
                        
            import ${clazzName};
                        
            import java.util.List;
                        
            public class ${serializerSimpleName} implements BeanSerializer {
                @Override
                public String serialize(Object bean) {
                    checkClass(bean);
                    ${clazzSimpleName} value = (${clazzSimpleName}) bean;
                    StringBuilder builder = new StringBuilder();
                    ${otherCode}
                    return builder.toString();
                }
                        
                @Override
                public List<Class<?>> getSupportedClasses() {
                    return List.of(${clazzSimpleName}.class);
                }
                        
            }
            """;

    /**
     * windows用"\"作为文件路径的划分符
     */
    public String pathSplitter = "\\";

}
