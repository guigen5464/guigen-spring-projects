package work.guigen.projects.xml.generator.mybatis;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import work.guigen.io.code.XmlGeneratorConfiguration;
import work.guigen.util.FileHelper;
import work.guigen.io.code.GeneratorHelper;

import java.util.Map;

/**
 * 生成attribute子类对应的代码
 * NOTE: 这个会覆盖原来的代码
 */

public class AttributeClassGenerator {
    public static void main(String[] args) {
        // parameter to modify
        String attributeName = "parameterType";
        String packageName = "work.guigen.projects.xml.dtd.mybatis.attribute";

        new AttributeClassGenerator().generateClass(attributeName, packageName);
    }

    public void generateClass(String attributeName, String packageName) {
        String clazzSimpleName = StringUtils.capitalize(attributeName) + "Attribute";

        Map<String, String> valueMap = Map.of(
                "clazzSimpleName", clazzSimpleName,
                "packageName", packageName,
                "attributeName", attributeName
        );
        String fileCode = new StringSubstitutor(valueMap).replace(templateCode);
        // 打印要生成的serializer文件的代码
//        System.out.println(fileCode);

        GeneratorHelper.setGeneratorConfiguration(new XmlGeneratorConfiguration());
        String fileName = new GeneratorHelper().getFileName(packageName, clazzSimpleName, true);
        System.out.println(fileName);

        new FileHelper().createNewFile(fileName);
        new FileHelper().writeIntoFile(fileName, fileCode);

    }

    public String templateCode = """
            package ${packageName};

            import lombok.EqualsAndHashCode;
            import lombok.Getter;
            import lombok.Setter;
            import work.guigen.projects.xml.annotation.Serializer;
            import work.guigen.projects.xml.dtd.Attribute;
            import work.guigen.projects.xml.serializer.AttributeSerializer;

            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = true)
            @Serializer(serializer = AttributeSerializer.class)
            public class ${clazzSimpleName} extends Attribute {
            
                public ${clazzSimpleName}() {
                    this(null);
                }
                
                public ${clazzSimpleName}(String value) {
                    super("${attributeName}", value);
                }

            }
            """;

}
