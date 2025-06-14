//package work.guigen.projects.util.xstream;
//
//import com.thoughtworks.xstream.XStream;
//import org.junit.jupiter.api.Test;
//import work.guigen.projects.configuration.MapperSql;
//
//public class XStreamSqlParser {
//    public static void main(String[] args) {
//        String xml = """
//                <mapper>
//                    <actionSql>select * from ${tableName}</actionSql>
//                    <whereSql>id = #{id}</whereSql>
//                </mapper>
//                """;
//
//        XStream xstream = new XStream();
//        xstream.processAnnotations(MapperSql.class); // 使用注解配置
//        xstream.alias("MapperSql", MapperSql.class); // 设置别名
//        xstream.allowTypes(new Class[]{MapperSql.class});
//
//        MapperSql mapperSql = (MapperSql) xstream.fromXML(xml);
//        System.out.println(mapperSql.getActionSql()); // "select * from ${tableName}"
//        System.out.println(mapperSql.getWhereSql());  // "id = #{id}"
//    }
//
//    @Test
//    public void test2(){
//        String xml = """
//                <mapper>
//                    select *
//                    from abc
//                    <where>id = #{id}</where>
//                </mapper>
//                """;
//
//        XStream xstream = new XStream();
//        xstream.processAnnotations(MapperSql.class); // 使用注解配置
//        xstream.alias("MapperSql", MapperSql.class); // 设置别名
//        xstream.allowTypes(new Class[]{MapperSql.class});
//
//        MapperSql mapperSql = (MapperSql) xstream.fromXML(xml);
//        System.out.println(mapperSql.getActionSql()); // "select * from ${tableName}"
//        System.out.println(mapperSql.getWhereSql());  // "id = #{id}"
//    }
//
//}