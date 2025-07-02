//package work.guigen.projects.xml.builder;
//
//import org.apache.commons.text.StringSubstitutor;
//import work.guigen.projects.configuration.MapperConfiguration;
//import work.guigen.projects.xml.dtd.mybatis.SelectElem;
//import work.guigen.projects.xml.helper.SqlHelper;
//import work.guigen.projects.xml.mapper.Select;
//
//import java.util.Map;
//
//public class InsertBuilder {
//    /**
//     * 根据 field 构建对应的 FieldResult 属性
//     */
//    public Insert build(String id, String resultMap, String content) {
//        return Select.builder()
//                .id(id)
//                .resultMap(resultMap)
//                .content(content).build();
//    }
//
//    public Select buildFind(String resultMap, String tableName) {
//        return build("find", resultMap,
//                // 美化打印
//                new SqlHelper().addTableBetweenLines(buildFindSql(tableName)));
//    }
//
//    /**
//     * 生成默认的 find sql语句。 可以自己进行腹泻
//     *
//     * @return 默认的find的sql语句
//     */
//    public String buildFindSql(String tableName) {
//        // 获取原始sql，填充表名等字段
//        return new StringSubstitutor(Map.of("tableName", tableName))
//                .replace(mapperConfiguration().selectSqlProperties().getFindSql());
//    }
//
//    public SelectElem buildGetOne(String resultMap, String tableName) {
//        return new SelectElem("find", resultMap, buildGetOneSql(tableName));
//    }
//
//    /**
//     * 生成默认的 find sql语句。 可以自己进行覆写
//     *
//     * @return 默认的find的sql语句
//     */
//    public String buildGetOneSql(String tableName) {
//        // 获取原始sql，填充表名等字段
//        return new StringSubstitutor(Map.of("tableName", tableName))
//                .replace(mapperConfiguration().selectSqlProperties().getGetOneSql());
//    }
//
//    /**
//     * 后续有可能改成注入的方式
//     */
//    public MapperConfiguration mapperConfiguration() {
//        return new MapperConfiguration();
//    }
//
//}
