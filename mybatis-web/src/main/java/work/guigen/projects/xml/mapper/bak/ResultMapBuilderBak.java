//package work.guigen.projects.util.mapper.bak;
//
//import com.thoughtworks.xstream.XStream;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import org.apache.commons.lang3.StringUtils;
//import work.guigen.projects.util.mapper.FieldResult;
//import work.guigen.projects.util.mapper.IdResult;
//import work.guigen.projects.util.mapper.ResultMap;
//import work.guigen.util.CaseUtils;
//
//import java.lang.reflect.Field;
//import java.util.List;
//import java.util.Map;
//
//@Data
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//public class ResultMapBuilderBak {
//
//    private Class<?> clazz;
//    /**
//     * 实体类id对应的字段。可以为null
//     */
//    private String entityId;
//    /**
//     * 暂时不使用了，原来计划用的，后来改了别的方式（注解）。
//     *
//     * 包含的字段，可以为null，可以为empty List。
//     * 但为null和list的含义不同。
//     * null表示不进行过滤字段，list表示过滤字段，所有字段都不保留
//     */
//    @Deprecated
//    private List<String> includedFieldNames;
//    /**
//     * 暂时不使用了，原来计划用的，后来改了别的方式（注解）。
//     *
//     * 不包含的字段，可以为null或empty List
//     * null和empty list的含义相同
//     * ------
//     * 如果includeFieldNames和excludeFieldNames同时存在，则先执行includedFieldNames的逻辑，
//     * 后执行excludedFieldNames的逻辑.
//     * 举例
//     * <pre>
//     * 假如实体类包含字段            "id","name","creatorId","createTime","updateTime
//     * includeFiledNames包含字段    "id","name","creatorId","createTime"四个字段
//     * excludedFieldNames包含字段   "createTime","updateTime"
//     * 则最终结果字段为             "id","name","creatorId"
//     * </pre>
//     * 但实际上这两个变量一般只写一个。
//     */
//    @Deprecated
//    private List<String> excludedFieldNames;
//
//    /**
//     * 还没开始做。没用到这里的需求
//     * 指定某几个字段对应的名字，不使用默认的驼峰转下划线的方式.
//     */
//    @Deprecated
//    private Map<String, String> map;
//
//    public String buildResult() {
//        String id = "id";
//
//        String typeName = clazz.getName();
//        // type
//        System.out.println(typeName);
//        System.out.println("type:\t\t" + clazz.getSimpleName());
//        // resultMap
//        // 首字母缩小
////        String uncapitalizeSimpleName = StringUtils.uncapitalize(clazz.getSimpleName());
////        System.out.println(uncapitalizeSimpleName);
//        String resultMapName = StringUtils.uncapitalize(clazz.getSimpleName()) + "ResultMap";
//        System.out.println("resultMap:\t" + resultMapName);
//        //
//        for (Field field : clazz.getDeclaredFields()) {
//            System.out.println(field.getName());
//            // 驼峰问题
//            System.out.println(CaseUtils.camelToSnake(field.getName()));
//        }
//        return null;
//    }
//
//    public void test() {
//        ResultMap resultMap = new ResultMap();
//        resultMap.setId("userResultMap");
//        resultMap.setType("work.guigen.projects.entity.ExampleAbc");
//        resultMap.setIdResult(IdResult.builder().column("id").property("id").build());
//        resultMap.setFieldResults(List.of(
//                FieldResult.builder().column("create_time").property("createTime").build(),
//                FieldResult.builder().column("update_time").property("updateTime").build()
//        ));
//        XStream xstream = new XStream();
//        xstream.aliasPackage("","work.guigen.projects.entity");
//        xstream.addImplicitCollection(FieldResult.class, "results");
//
//    }
//
////      <resultMap id="userResultMap" type="work.guigen.projects.entity.ExampleAbc">
////          <id column="id" property="id"/>
////          <result column="create_time" property="createTime"/>
////          <result column="update_time" property="updateTime"/>
////      </resultMap>
////
////      <resultMap id="jenkinsToolResultMap" type="work.guigen.projects.devops.entity.JenkinsTool">
////        <id column="id" property="id"/>
////        <result column="display_name" property="displayName"/>
////        <collection property="versions" ofType="work.guigen.projects.devops.entity.JenkinsToolVersion">
////            <id column="version_id" property="id"/>
////            <result column="tool_id" property="toolId"/>
////            <result column="version_name" property="name"/>
////        </collection>
////      </resultMap>
//
//}
