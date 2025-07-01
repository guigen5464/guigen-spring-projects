package work.guigen.projects.xml.recognizer.mybatis;

import work.guigen.projects.annotation.MapperExclude;
import work.guigen.projects.annotation.MapperInclude;
import work.guigen.projects.xml.annotation.mybatis.MapperClass;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.projects.xml.dtd.mybatis.IdElem;
import work.guigen.projects.xml.dtd.mybatis.ResultElem;
import work.guigen.util.CaseUtils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MybatisClassRecognizer {

    /**
     * 根据类的注解识别id字段
     */
    public List<Element> recognizeIdElemAndFieldElems(Class<?> clazz) {
        List<Element> fieldElements = new ArrayList<>();
        // 识别需要的字段
        List<Field> resultFields = recognizeMapperFields(clazz);
        // id字段
        IdElem idElem = recognizeIdElemByFields(resultFields);
        if (idElem != null) {
            fieldElements.add(idElem);
        }
        // result字段
        List<ResultElem> resultElems = recognizeResultElemsByFields(resultFields);
        fieldElements.addAll(resultElems);
        return fieldElements;
    }

    /**
     * 根据类的注解识别id字段
     */
    public IdElem recognizeIdElem(Class<?> clazz) {
        List<Field> resultFields = recognizeMapperFields(clazz);
        return recognizeIdElemByFields(resultFields);
    }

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
     * 打算复用lombok中include和exclude的逻辑
     * 1. 默认情况下都包含（无注解）
     * 2. 包含exclude则排除（无论是否包含include，exclude的优先级更高）
     * 3. 如果类上（非字段）存在include注解，并且有类似onlyExplicitlyIncluded（只展示显示包含的字段）的变量
     * 则只包含有include的变量
     */
    public List<ResultElem> recognizeResultElems(Class<?> clazz) {
        List<Field> resultFields = recognizeMapperFields(clazz);
        return recognizeResultElemsByFields(resultFields);
    }

    public List<ResultElem> recognizeResultElemsByFields(List<Field> fields) {
        return fields.stream()
                .filter(field -> !field.isAnnotationPresent(MapperInclude.class)
                        || !field.getAnnotation(MapperInclude.class).isId())
                .map(this::constructResultElem).toList();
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
     * 根据field构建 ResultElem
     */
    public ResultElem constructResultElem(Field field) {
        String column = CaseUtils.camelToSnake(field.getName());
        String property = field.getName();
        return new ResultElem(column, property);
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

}
