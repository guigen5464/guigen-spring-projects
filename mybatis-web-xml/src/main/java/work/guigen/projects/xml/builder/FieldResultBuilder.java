package work.guigen.projects.xml.builder;

import work.guigen.projects.xml.dtd.mybatis.ResultElem;
import work.guigen.projects.xml.mapper.FieldResult;
import work.guigen.util.CaseUtils;

import java.lang.reflect.Field;
import java.util.List;

public class FieldResultBuilder {
    /**
     * 根据 field 构建对应的 FieldResult 属性
     */
    public FieldResult build(Field field) {
        String property = field.getName();
        String column = CaseUtils.camelToSnake(field.getName());
        return FieldResult.builder()
                .column(column)
                .property(property)
                .build();
    }


    /**
     * 根据 field 列表构建对应的 FieldResult 列表
     */
    public List<FieldResult> buildList(List<Field> fields) {
        return fields.stream().map(this::build).toList();
    }

}
