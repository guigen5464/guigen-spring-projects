package work.guigen.projects.xml.helper.mybatis;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.text.StringSubstitutor;
import work.guigen.projects.xml.dtd.mybatis.SelectElem;
import work.guigen.projects.xml.properties.mybatis.MapperConfiguration;

import java.util.Map;

public class SelectElemHelper {
    @Getter
    @Setter
    private MapperConfiguration mapperConfiguration = new MapperConfiguration();

//    public SelectElem createDefault() {
//        SelectElem value = new SelectElem();
//
//        return value;
//    }

    public SelectElem recognizeFind(Class<?> clazz) {
        new MapperElemHelper().checkClazzNotNull(clazz);
        String resultMapName = new ResultMapElemHelper().getDefaultResultMapName(clazz);
        String tableName = new MapperElemHelper().getDefaultTableName(clazz);
        String value = new StringSubstitutor(Map.of("tableName", tableName))
                .replace(mapperConfiguration.selectSqlProperties().getFindSql());
        return new SelectElem("find", resultMapName, value);
    }

    public SelectElem recognizeGetOne(Class<?> clazz) {
        new MapperElemHelper().checkClazzNotNull(clazz);
        String resultMapName = new ResultMapElemHelper().getDefaultResultMapName(clazz);
        String tableName = new MapperElemHelper().getDefaultTableName(clazz);
        String value = new StringSubstitutor(Map.of("tableName", tableName))
                .replace(mapperConfiguration.selectSqlProperties().getGetOneSql());
        return new SelectElem("getOne", resultMapName, value);
    }

}
