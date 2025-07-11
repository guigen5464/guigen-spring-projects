package work.guigen.projects.xml.helper.mybatis;

import work.guigen.projects.annotation.MapperClass;
import work.guigen.projects.annotation.MapperExclude;
import work.guigen.projects.annotation.MapperInclude;
import work.guigen.projects.xml.dtd.mybatis.IdElem;
import work.guigen.projects.xml.dtd.mybatis.ResultElem;
import work.guigen.projects.xml.dtd.mybatis.ResultFieldElem;
import work.guigen.util.CaseUtils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ResultFieldElemHelper {

    public IdElem recognizeIdElemByFields(List<Field> fields) {
        for (Field field : fields) {
            if (field.isAnnotationPresent(MapperInclude.class)
                    && field.getAnnotation(MapperInclude.class).isId()) {
                return constructIdElem(field);
            }
        }
        return null;
    }

    /**
     * 识别出mapper文件中需要的字段。比如resultMap，insert sql语句中的字段
     */
    public List<Field> recognizeMapperFields(Class<?> clazz) {
        List<Field> resultFields = new ArrayList<>();
        Field[] declaredFields = clazz.getDeclaredFields();
        List<Field> fieldsWithoutExclude = Arrays.stream(declaredFields)
                .filter(field -> !field.isAnnotationPresent(MapperExclude.class))
                .toList();
        // 是否需要显示声明
        MapperClass mapperClass = clazz.getAnnotation(MapperClass.class);
        boolean explicitlyIncluded = mapperClass != null && mapperClass.onlyExplicitlyIncluded();
        for (Field field : fieldsWithoutExclude) {
            if (!explicitlyIncluded || field.isAnnotationPresent(MapperInclude.class)) {
                resultFields.add(field);
            }
        }
        return resultFields;
    }

    /**
     * 根据field构建 IdElem
     */
    public IdElem constructIdElem(Field field) {
        String property = field.getName();
        // 驼峰命名法转下划线命名法（也叫蛇形命名法）
        String column = CaseUtils.camelToSnake(field.getName());
        return new IdElem(column, property);
    }


    public List<ResultElem> recognizeResultElemsByFields(List<Field> fields) {
        return fields.stream()
                .filter(field -> !field.isAnnotationPresent(MapperInclude.class)
                        || !field.getAnnotation(MapperInclude.class).isId())
                .map(this::constructResultElem).toList();
    }

    /**
     * 根据field构建 ResultElem
     */
    public ResultElem constructResultElem(Field field) {
        String column = CaseUtils.camelToSnake(field.getName());
        String property = field.getName();
        return new ResultElem(column, property);
    }


    public List<ResultFieldElem> recognizeIdElemAndResultElems(List<Field> fields) {
        List<ResultFieldElem> list = new ArrayList<>();
        for (Field field : fields) {
            if (field.isAnnotationPresent(MapperInclude.class)
                    && field.getAnnotation(MapperInclude.class).isId()) {
                list.add(constructIdElem(field));
            } else {
                list.add(constructResultElem(field));
            }
        }
        return list;
    }

}
