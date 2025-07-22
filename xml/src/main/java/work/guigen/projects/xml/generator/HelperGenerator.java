package work.guigen.projects.xml.generator;

import lombok.Getter;
import lombok.Setter;
import work.guigen.annotation.Unstable;
import work.guigen.recognizer.JavaClassRecognizer;
import work.guigen.util.PackageHelper;

import java.util.Map;
import java.util.function.Function;

/**
 * 生成序列化类对应的代码
 * NOTE: 这个会覆盖原来的代码
 * NOTE: 这个类主要用于方便生成代码。代码容易变动
 */
@Unstable
public class HelperGenerator extends JavaClassRecognizer {
    @Getter
    @Setter
    private PackageHelper packageHelper = new PackageHelper();

    @Override
    public Function<Class<?>, String> getNewPackageName() {
        return cl -> getPackageHelper().getHelperPackageName(cl);
    }

    @Override
    public Function<Class<?>, String> getNewClassSimpleName() {
        return cl -> cl.getSimpleName() + "Helper";
    }

    @Override
    public Map<String, String> appendValueMap(Class<?> clazz) {
        String helperSimpleName = getNewClassSimpleName().apply(clazz);
        String helperPackageName = getNewPackageName().apply(clazz);
        return Map.of(
                "helperSimpleName", helperSimpleName,
                "helperPackageName", helperPackageName
        );
    }

    @Getter
    @Setter
    public String template = """
            package ${helperPackageName};
              
            import ${entityPackageName}.${entitySimpleName};
              
            public class ${helperSimpleName} {
                public ${entitySimpleName} createDefault() {
                    ${entitySimpleName} value = new ${entitySimpleName}();

                    return value;
                }
              
            }
            """;


}
