package work.guigen.projects.java.recognizer.mybatis;

import org.apache.commons.text.StringSubstitutor;
import work.guigen.io.StringSerializableContainer;
import work.guigen.recognizer.Recognizer;
import work.guigen.util.PackageHelper;

import java.util.Map;

public class DaoRecognizer implements Recognizer<StringSerializableContainer> {

    @Override
    public StringSerializableContainer recognize(Class<?> clazz) {
        String packageName = packageHelper().getFullDaoPackage(clazz);
        String clazzName = clazz.getName();
        String clazzSimpleName = clazz.getSimpleName();
        String daoSimpleName = new PackageHelper().getDaoName(clazz);
        return new StringSerializableContainer(
                new StringSubstitutor(Map.of(
                        "packageName", packageName,
                        "clazzName", clazzName,
                        "clazzSimpleName", clazzSimpleName,
                        "daoSimpleName", daoSimpleName
                )).replace(template));
    }

    @Override
    public String getFilePath(Class<?> clazz, String module, String codeRoot) {
        return getFilePathToCreate(clazz, module, codeRoot,
                cl -> packageHelper().getFullDaoPackage(cl).replaceAll("\\.", "\\\\"),
                cl -> packageHelper().getDaoName(cl) + ".java");
    }

    public String template = """
            package ${packageName};
                        
            import org.apache.ibatis.annotations.Mapper;
            import work.guigen.projects.dao.BaseDao;
            import ${clazzName};
                        
            /**
             * ${clazzSimpleName}
             */
            @Mapper
            public interface ${daoSimpleName} extends BaseDao<${clazzSimpleName}> {
                        
            }
            """;

}
