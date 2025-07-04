package work.guigen.projects.xml;

import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.util.PackageHelper;
import work.guigen.projects.xml.dtd.*;
import work.guigen.projects.xml.dtd.mybatis.*;
import work.guigen.projects.xml.generator.FileHelper;
import work.guigen.projects.xml.generator.GeneratorHelper;

import java.util.Map;

/**
 * 生成序列化类对应的代码
 * NOTE: 这个会覆盖原来的代码
 */
public class HelperGenerator {
    public static void main(String[] args) {
        Class<?> clazz = IdElem.class;
        new HelperGenerator().generateClass(clazz);
    }

    public void generateClass(Class<?> clazz) {
        String clazzSimpleName = clazz.getSimpleName();
        String clazzPackageName = clazz.getPackageName();
        String helperSimpleName = clazzSimpleName + "Helper";
        String helperPackageName = new PackageHelper().getHelperPackage(clazz, "dtd");

        Map<String, String> valueMap = Map.of(
                "clazzSimpleName", clazzSimpleName,
                "clazzPackageName", clazzPackageName,
                "helperSimpleName", helperSimpleName,
                "helperPackageName", helperPackageName
        );
        String fileCode = new StringSubstitutor(valueMap).replace(templateCode);
        // 打印要生成的文件的代码
//        System.out.println(fileCode);


        String fileName = new GeneratorHelper().getFileName(helperPackageName, helperSimpleName, true);

        System.out.println(fileName);
        new FileHelper().createNewFile(fileName);
        new FileHelper().writeIntoFile(fileName, fileCode);
    }

    public String templateCode = """
            package ${helperPackageName};
              
            import ${clazzPackageName}.${clazzSimpleName};
              
            public class ${helperSimpleName} {
                public ${clazzSimpleName} createDefault() {
                    ${clazzSimpleName} value = new ${clazzSimpleName}();

                    return value;
                }
              
            }
            """;
}
