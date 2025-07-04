package work.guigen.projects.xml.helper.mybatis;

import work.guigen.projects.annotation.MapperInclude;
import work.guigen.projects.xml.dtd.mybatis.ResultElem;
import work.guigen.util.CaseUtils;

import java.lang.reflect.Field;
import java.util.List;

public class ResultElemHelper extends ResultFieldElemHelper {
//    public ResultElem createDefault() {
//        ResultElem value = new ResultElem();
//
//        return value;
//    }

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
     * 根据field构建 ResultElem
     */
    public ResultElem constructResultElem(Field field) {
        String column = CaseUtils.camelToSnake(field.getName());
        String property = field.getName();
        return new ResultElem(column, property);
    }

}
