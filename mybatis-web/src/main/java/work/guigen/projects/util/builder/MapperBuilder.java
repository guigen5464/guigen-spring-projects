package work.guigen.projects.util.builder;

import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.util.mapper.Mapper;
import work.guigen.util.CaseUtils;

import java.util.Arrays;

public class MapperBuilder {
    @Getter
    @Setter
    private ResultMapperBuilder resultMapperBuilder = new ResultMapperBuilder();

    public Mapper build(Class<?> entityClazz, Class<?> daoClazz) {
        return build(entityClazz, daoClazz.getName());
    }

    /**
     * 使用通用的dao的位置构建 Mapper 对象
     *
     * @param entityClazz
     * @return
     */
    public Mapper buildWithDefaultDao(Class<?> entityClazz) {
        String simpleDaoName = entityClazz.getSimpleName() + "Dao";
        if (entityClazz.getPackageName().isBlank()) {
            return build(entityClazz, simpleDaoName);
        }
        String[] packages = entityClazz.getPackageName().split("\\.");
        String[] newPackages = Arrays.copyOf(packages, packages.length);
        if (newPackages.length > 0) {
            // 最后一级设为"dao"
            newPackages[newPackages.length - 1] = "dao";
        }
        String daoName = String.join(".", newPackages) + "." + simpleDaoName;
        return build(entityClazz, daoName);
    }

    public Mapper build(Class<?> entityClazz, String daoName) {
        Mapper mapper = new Mapper();
        mapper.setNamespace(daoName);
        mapper.setResultMap(resultMapperBuilder.buildResultMap(entityClazz));
        return mapper;
    }

}
