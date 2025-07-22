package work.guigen.projects.java.recognizer.mybatis;

import lombok.Getter;
import lombok.Setter;
import work.guigen.recognizer.JavaClassRecognizer;

import java.util.function.Function;

public class ServiceRecognizer extends JavaClassRecognizer {

    @Override
    public Function<Class<?>, String> getNewPackageName() {
        return cl -> getPackageHelper().getServicePackageName(cl);
    }

    @Override
    public Function<Class<?>, String> getNewClassSimpleName() {
        return cl -> getPackageHelper().getServiceSimpleName(cl);
    }

    @Getter
    @Setter
    public String template = """
            package ${servicePackageName};

            import work.guigen.projects.service.BaseService;
            import ${entityPackageName}.${entitySimpleName};

            /**
             * ${comment}
             */
            public interface ${serviceSimpleName} extends BaseService<${entitySimpleName}> {

            }
            """;

}
