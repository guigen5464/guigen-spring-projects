package work.guigen.projects.java.recognizer.mybatis;

import lombok.Getter;
import lombok.Setter;
import work.guigen.recognizer.JavaClassRecognizer;

import java.util.function.Function;

public class ServiceImplRecognizer extends JavaClassRecognizer {

    @Override
    public Function<Class<?>, String> getNewPackageName() {
        return cl -> getPackageHelper().getServiceImplPackageName(cl);
    }

    @Override
    public Function<Class<?>, String> getNewClassSimpleName() {
        return cl -> getPackageHelper().getServiceImplSimpleName(cl);
    }

    @Getter
    @Setter
    public String template = """
            package ${serviceImplPackageName};

            import lombok.Getter;
            import org.springframework.stereotype.Service;
            import ${daoPackageName}.${daoSimpleName};
            import ${entityPackageName}.${entitySimpleName};
            import ${servicePackageName}.${serviceSimpleName};
            import work.guigen.projects.service.impl.AbstractBaseServiceImpl;

            /**
             * ${comment}
             */
            @Service
            public class ${serviceImplSimpleName} extends AbstractBaseServiceImpl<${entitySimpleName}, ${daoSimpleName}> implements ${serviceSimpleName} {
                @Getter
                private final ${daoSimpleName} dao;

                public ${serviceImplSimpleName}(${daoSimpleName} dao) {
                    this.dao = dao;
                }

            }
            """;

}
