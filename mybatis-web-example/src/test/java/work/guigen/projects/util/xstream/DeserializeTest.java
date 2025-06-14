//package work.guigen.projects.util.xstream;
//
//import com.thoughtworks.xstream.XStream;
//import org.junit.jupiter.api.Test;
//import work.guigen.projects.configuration.MapperSql;
//import work.guigen.projects.util.helper.XStreamHelper;
//
//public class DeserializeTest {
//    @Test
//    public void testDeserialize() {
//        String sql = """
//                <MapperSql>
//                    <sql><![CDATA[
//                        select *
//                        from ${tableName}
//                        <where>
//                            id = #{id}
//                        </where>
//                    ]]></sql>
//                </MapperSql>
//                """;
//
//        XStream xStream = XStreamHelper.getDefaultXStream();
//        xStream.processAnnotations(MapperSql.class);
//        xStream.allowTypes(new Class[]{MapperSql.class});
//
//
//        MapperSql mapperSql = (MapperSql) xStream.fromXML(sql);
//        System.out.println(mapperSql);
//    }
//
//}
