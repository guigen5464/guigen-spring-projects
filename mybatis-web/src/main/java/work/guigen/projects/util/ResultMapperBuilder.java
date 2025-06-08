package work.guigen.projects.util;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;
import work.guigen.projects.annotation.MapperExclude;
import work.guigen.projects.annotation.MapperId;
import work.guigen.projects.annotation.MapperInclude;
import work.guigen.projects.util.mapper.IdResult;
import work.guigen.projects.util.mapper.ResultMap;
import work.guigen.util.CaseUtils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * 构造Mapper文档
 */
public class ResultMapperBuilder {
    @Getter
    @Setter
    private FieldResultBuilder fieldResultBuilder = new FieldResultBuilder();

    /**
     * 根据clazz构造resultMap
     *
     * @param clazz 要构造xml文件的实体类
     * @return ResultMap
     */
    public ResultMap buildResultMap(Class<?> clazz) {
        ResultMap resultMap = new ResultMap();
        resultMap.setFieldResults(new ArrayList<>());
        // 设置resultMap名字
        resultMap.setId(getResultMapName(clazz));
        // 设置type
        resultMap.setType(clazz.getName());
        // 校验实体类
        validate(clazz);
        // 设置表对应的id字段。（即处理MapperId注解）
        setIdColumn(clazz, resultMap);
        // 设置表对应的id之外的字段
        setFieldColumn(clazz, resultMap);
        return resultMap;
    }

    /**
     * 校验类中MapperId、MapperInclude、MapperExclude注解的使用是否有问题
     */
    public void validate(Class<?> clazz) {
        // 不能包含两个id，即同一个类的多个包含@MapperInclude注解的字段中，最多只有一个isId为true的。
        List<Field> fields = Arrays.stream(clazz.getDeclaredFields())
                .filter(field ->
                        field.getAnnotation(MapperId.class) != null)
                .toList();
        if (fields.size() > 1) {
            throw new IllegalArgumentException("类" + clazz.getName() + "包含多个isId为true的注解。同一个类中只能包含一个isId为true的注解");
        }
    }

    /**
     * 根据clazz获取resultMap名字
     */
    public String getResultMapName(Class<?> clazz) {
        return StringUtils.uncapitalize(clazz.getSimpleName()) + "ResultMap";
    }

    /**
     * 设置表对应的id字段。（即处理MapperId注解）
     */
    public void setIdColumn(Class<?> clazz, ResultMap resultMap) {
        Optional<Field> idField = Arrays.stream(clazz.getDeclaredFields())
                .filter(field -> field.getAnnotation(MapperId.class) != null).findAny();
        idField.ifPresent(field -> {
            String property = field.getName();
            // 驼峰命名法转下划线命名法（也叫蛇形命名法）
            String column = CaseUtils.camelToSnake(field.getName());
            resultMap.setIdResult(IdResult.builder().column(column).property(property).build());
        });
    }

    /**
     * 设置id字段之外的其他表格字段。（即处理MapperInclude和MapperExclude注解）
     */
    public void setFieldColumn(Class<?> clazz, ResultMap resultMap) {
        // 如果包含MapperInclude的话，则识别包含MapperInclude的字段作为生成的字段
        List<Field> mapperIncludeFields = Arrays.stream(clazz.getDeclaredFields())
                .filter(field -> field.getAnnotation(MapperInclude.class) != null).toList();
        if (!mapperIncludeFields.isEmpty()) {
            resultMap.getFieldResults().addAll(fieldResultBuilder.buildList(mapperIncludeFields));
        } else if (Arrays.stream(clazz.getDeclaredFields())
                .anyMatch(field -> field.getAnnotation(MapperExclude.class) != null)) {
            // 如果不包含MapperInclude，但是包含MapperExclude，
            // 则识别所有不包含 MapperExclude 和 MapperId 的字段
            // 如果两个注解都没有，则不进行任何处理
            List<Field> includeFields = Arrays.stream(clazz.getDeclaredFields())
                    .filter(field -> field.getAnnotation(MapperExclude.class) == null
                            && field.getAnnotation(MapperId.class) == null)
                    .toList();
            resultMap.getFieldResults().addAll(fieldResultBuilder.buildList(includeFields));
        }
    }

}
