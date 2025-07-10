package work.guigen.projects.xml.generator.mybatis;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import work.guigen.io.code.XmlGeneratorConfiguration;
import work.guigen.util.FileHelper;
import work.guigen.io.code.GeneratorHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SqlElemGenerator {
    public static void main(String[] args) {
        new SqlElemGenerator().generateSelectElem();
//        new SqlElemGenerator().generateInsertElem();
    }

    public void generateSelectElem() {
        // parameter to modify
        String operation = "select";
        List<String> properties = List.of(
                "id",
                "resultMap");
        String comment = "";
        String packageName = "work.guigen.projects.xml.dtd.mybatis";
        new SqlElemGenerator().generateClass(packageName, operation, properties, comment);
    }

    public void generateInsertElem() {
        // parameter to modify
        String operation = "insert";
        List<String> properties = List.of(
                "id",
                "keyProperty",
                "keyColumn",
                "useGeneratedKeys",
                "parameterType");
        String comment = """
                
                \t/**
                \t * @param id               id
                \t * @param keyProperty      keyProperty
                \t * @param keyColumn        keyColumn
                \t * @param useGeneratedKeys useGeneratedKeys。true or false
                \t * @param parameterType    parameterType
                \t * @param value            value
                \t */""";
        String packageName = "work.guigen.projects.xml.dtd.mybatis";
        new SqlElemGenerator().generateClass(packageName, operation, properties, comment);
    }

    public void generateClass(String packageName, String operation, List<String> properties, String comment) {
        String clazzSimpleName = StringUtils.capitalize(operation) + "Elem";

        StringBuilder argumentsBuilder1 = new StringBuilder();
        StringBuilder parametersBuilder2 = new StringBuilder();
        StringBuilder argumentsBuilder2 = new StringBuilder();
        StringBuilder parametersBuilder3 = new StringBuilder();
        StringBuilder addAttributeBuilder = new StringBuilder();
        StringBuilder setAttributeBuilder = new StringBuilder();
        if (CollectionUtils.isNotEmpty(properties)) {
            // arguments1
            argumentsBuilder1.append(StringUtils.repeat("null", ", ", properties.size()));
            // parameters2
            // 参数前加上 "String "
            List<String> parameters2 = properties.stream().map(p -> "String " + p).toList();
            parametersBuilder2.append(String.join(", ", parameters2));
            // arguments2
            argumentsBuilder2.append(String.join(", ", properties));
            argumentsBuilder2.append(", null");
            // parameters3
            List<String> propertiesWithValue = new ArrayList<>(properties);
            propertiesWithValue.add("value");
            // 参数前加上 "String "
            List<String> parameters3 = propertiesWithValue.stream().map(p -> "String " + p).toList();
            parametersBuilder3.append(String.join(", ", parameters3));
            // addAttribute
            for (String property : properties) {
                Map<String, String> addAttributeMap = Map.of(
                        "property", property,
                        "capitalizedProperty", StringUtils.capitalize(property)
                );
                addAttributeBuilder.append(new StringSubstitutor(addAttributeMap).replace(addAttributeTemplate));
            }
            // setAttribute
            for (String property : properties) {
                String capitalizedProperty = StringUtils.capitalize(property);
                setAttributeBuilder.append(
                        new StringSubstitutor(Map.of("capitalizedProperty", capitalizedProperty))
                                .replace(setAttributeTemplate));
            }
        }

        Map<String, String> valueMap = Map.of(
                "packageName", packageName,
                "clazzSimpleName", clazzSimpleName,
                "operation", operation,
                "arguments1", argumentsBuilder1.toString(),
                "parameters2", parametersBuilder2.toString(),
                "arguments2", argumentsBuilder2.toString(),
                "parameters3", parametersBuilder3.toString(),
                "addAttribute", addAttributeBuilder.toString(),
                "setAttribute", setAttributeBuilder.toString(),
                "comment", comment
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

    public String addAttributeTemplate = """
                        
            \t\tif (${property} != null) {
            \t\t    addAttribute(new ${capitalizedProperty}Attribute(${property}));
            \t\t}""";
    public String setAttributeTemplate = """
                        
            \tpublic void set${capitalizedProperty}(String value) {
            \t    setAttribute(${capitalizedProperty}Attribute.class, value);
            \t}
            """;


    public String templateCode = """
            package ${packageName};

            import lombok.EqualsAndHashCode;
            import lombok.Getter;
            import lombok.Setter;
            import work.guigen.projects.xml.annotation.Serializer;
            import work.guigen.projects.xml.dtd.*;
            import work.guigen.projects.xml.dtd.mybatis.attribute.*;
            import work.guigen.projects.xml.serializer.ElementSerializer;

            import java.util.List;

            /**
             *
             */
            @Getter
            @Setter
            @EqualsAndHashCode(callSuper = true)
            @Serializer(serializer = ElementSerializer.class)
            public class ${clazzSimpleName} extends SqlElem {

                public ${clazzSimpleName}() {
                    this(${arguments1});
                }

                public ${clazzSimpleName}(${parameters2}) {
                    this(${arguments2});
                }
                ${comment}
                public ${clazzSimpleName}(${parameters3}) {
                    super(new STag("${operation}", null), null);${addAttribute}
                    withETag();
                    setContent(new Content(List.of(new ContentElement(new CharData(value)))));
                }
                ${setAttribute}
            }
            """;

}
