package work.guigen.projects.xml.helper.mybatis;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.xml.dtd.mybatis.IdElem;
import work.guigen.projects.xml.dtd.mybatis.InsertElem;
import work.guigen.projects.xml.dtd.mybatis.ResultElem;
import work.guigen.projects.xml.dtd.mybatis.ResultFieldElem;
import work.guigen.projects.xml.dtd.mybatis.attribute.ColumnAttribute;
import work.guigen.projects.xml.dtd.mybatis.attribute.PropertyAttribute;
import work.guigen.projects.xml.properties.mybatis.MapperConfiguration;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

public class InsertElemHelper {
    @Getter
    @Setter
    private MapperConfiguration mapperConfiguration = new MapperConfiguration();

//    public InsertElem createDefault() {
//        InsertElem value = new InsertElem();
//
//        return value;
//    }

    public InsertElem recognizeSave(Class<?> clazz) {
        new MapperElemHelper().checkClazzNotNull(clazz);
        String tableName = new MapperElemHelper().getDefaultTableName(clazz);

        IdElem idElem = new IdElemHelper().recognizeIdElem(clazz);
        String keyProperty = null;
        String keyColumn = null;
        String useGeneratedKeys = null;
        String parameterType = clazz.getName();
        if (idElem != null) {
            keyColumn = idElem.getAttribute(ColumnAttribute.class).getValue();
            keyProperty = idElem.getAttribute(PropertyAttribute.class).getValue();
            useGeneratedKeys = "true";
        }
        // 获取value
        // columns 和 values
        List<ResultElem> resultElems = new ResultElemHelper().recognizeResultElems(clazz);
        String insertColumns = getInsertColumns(resultElems);
        String insertValues = getInsertValues(resultElems);
        String value = new StringSubstitutor(Map.of(
                "tableName", tableName,
                "insertColumns", insertColumns,
                "insertValues", insertValues
        ))
                .replace(mapperConfiguration.insertSqlProperties().getSaveSql());
        // TODO 最好制定column和property在代码中出现的顺序
        return new InsertElem("save", keyProperty, keyColumn, useGeneratedKeys, parameterType, value);
    }

    /**
     * 获取要插入的表的列名
     */
    public String getInsertColumns(List<? extends ResultFieldElem> resultElems) {
        List<String> values = resultElems.stream()
                .map(resultElem -> resultElem.getAttribute(ColumnAttribute.class).getValue())
                .toList();
        return String.join(", ", values);
    }

    /**
     * 获取要插入的表的列名
     */
    public String getInsertValues(List<? extends ResultFieldElem> resultElems) {
        List<String> values = resultElems.stream()
                .map(resultElem ->
                        "#{e." + resultElem.getAttribute(PropertyAttribute.class).getValue() + "}")
                .toList();
        return String.join(", ", values);
    }

    private String saveSql = """
            insert into ${tableName}(${insertColumns})
            values (${insertValues})""";
    public String t = """
            insert into user(name, username, email, passwd, source_type)
            values (#{e.name}, #{e.username}, #{e.email}, #{e.passwd}, #{e.sourceType})""";


    public InsertElem recognizeSaveWithId(Class<?> clazz) {
        new MapperElemHelper().checkClazzNotNull(clazz);
        String tableName = new MapperElemHelper().getDefaultTableName(clazz);

        String parameterType = clazz.getName();
        //
        List<Field> fields = new ResultElemHelper().recognizeMapperFields(clazz);
        // 获取value
        // columns 和 values
        List<ResultFieldElem> resultElems = new ResultElemHelper().recognizeIdElemAndResultElems(fields);
        String insertColumns = getInsertColumns(resultElems);
        String insertValues = getInsertValues(resultElems);
        String value = new StringSubstitutor(Map.of(
                "tableName", tableName,
                "insertColumns", insertColumns,
                "insertValues", insertValues
        ))
                .replace(mapperConfiguration.insertSqlProperties().getSaveSql());
        InsertElem insertElem = new InsertElem();
        insertElem.setId("saveWithId");
        insertElem.setParameterType(parameterType);
        insertElem.setValue(value);
        return insertElem;
    }

}
