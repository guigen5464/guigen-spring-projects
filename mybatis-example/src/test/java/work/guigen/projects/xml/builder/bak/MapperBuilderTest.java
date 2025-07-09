//package work.guigen.projects.util.builder.bak;
//
//import com.thoughtworks.xstream.XStream;
//import org.junit.jupiter.api.Test;
//import work.guigen.projects.entity.ExampleAbc;
//import work.guigen.projects.util.builder.MapperBuilder;
//import work.guigen.projects.util.mapper.Mapper;
//
//import java.util.Arrays;
//
//public class MapperBuilderTest {
//    @Test
//    public void test() {
//        Class<?> clazz = ExampleAbc.class;
//        MapperBuilder mapperBuilder = new MapperBuilder();
//        Mapper mapper = mapperBuilder.buildWithDefaultDao(clazz);
//        XStream xstream = new XStream();
//        // 自动检测注解
//        xstream.autodetectAnnotations(true);
//        System.out.println(xstream.toXML(mapper));
//    }
//
//    @Test
//    public void testCopyOfRange() {
//        String[] packages = ExampleAbc.class.getPackageName().split("\\.");
//        System.out.println(Arrays.toString(packages));
//        System.out.println(Arrays.toString(Arrays.copyOfRange(packages, 0, packages.length - 1)));
//        packages = new String[]{"work"};
//        System.out.println(Arrays.toString(packages));
//        System.out.println(Arrays.toString(Arrays.copyOfRange(packages, 0, packages.length - 1)));
//    }
//
//}
