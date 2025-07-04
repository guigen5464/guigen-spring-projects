package work.guigen.projects.xml;

import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.util.PackageHelper;
import work.guigen.projects.xml.dtd.*;
import work.guigen.projects.xml.dtd.mybatis.MapperElem;
import work.guigen.projects.xml.generator.FileHelper;
import work.guigen.projects.xml.generator.GeneratorHelper;

import java.util.Map;

/**
 * 生成序列化类对应的代码
 * NOTE: 这个会覆盖原来的代码
 */
public class SerializerGenerator {
    public static void main(String[] args) {
        Class<?> clazz = XmlDocument.class;
        new SerializerGenerator().generateClass(clazz);
    }

    public void generateClass(Class<?> clazz) {
        String clazzName = clazz.getName();
        String clazzSimpleName = clazz.getSimpleName();

        String serializerSimpleName = clazzSimpleName + "Serializer";
        String serializerPackageName = new PackageHelper().getSerializerPackage(clazz, "dtd");
        String otherCode = "";

        Map<String, String> valueMap = Map.of(
                "clazzName", clazzName,
                "clazzSimpleName", clazzSimpleName,
                "serializerSimpleName", serializerSimpleName,
                "serializerPackageName", serializerPackageName,
                "otherCode", otherCode
        );
        String serializerFileCode = new StringSubstitutor(valueMap).replace(templateCode);
        // 打印要生成的serializer文件的代码
//        System.out.println(serializerFileCode);


        String serializerFileName = new GeneratorHelper().getFileName(serializerPackageName, serializerSimpleName, true);

        System.out.println(serializerFileName);
        new FileHelper().createNewFile(serializerFileName);
        new FileHelper().writeIntoFile(serializerFileName, serializerFileCode);
    }

    public String templateCode = """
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


}
