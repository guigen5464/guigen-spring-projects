package work.guigen.projects.java.recognizer.mybatis;

import lombok.Getter;
import lombok.Setter;
import work.guigen.recognizer.JavaClassRecognizer;

import java.util.function.Function;

public class DaoRecognizer extends JavaClassRecognizer {

    @Override
    public Function<Class<?>, String> getNewPackageName() {
        return cl -> getPackageHelper().getDaoPackageName(cl);
    }

    @Override
    public Function<Class<?>, String> getNewClassSimpleName() {
        return cl -> getPackageHelper().getDaoSimpleName(cl);
    }

    @Getter
    @Setter
    public String template = """
            package ${daoPackageName};
                        
            import org.apache.ibatis.annotations.Mapper;
            import work.guigen.projects.dao.BaseDao;
            import ${entityPackageName}.${entitySimpleName};
                        
            /**
             * ${comment}
             */
            @Mapper
            public interface ${daoSimpleName} extends BaseDao<${entitySimpleName}> {
                        
            }
            """;

}
