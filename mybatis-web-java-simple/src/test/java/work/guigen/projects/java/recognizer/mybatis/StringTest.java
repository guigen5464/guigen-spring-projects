package work.guigen.projects.java.recognizer.mybatis;

import org.junit.jupiter.api.Test;
import work.guigen.projects.demo.entity.ExampleC;
import work.guigen.util.PackageHelper;

public class StringTest {

    @Test
    public void test() {
//        Class<?> cl = ExampleC.class;
//        System.out.println(new PackageHelper().getFullDaoPackage(cl));
//        System.out.println(new PackageHelper().getFullDaoPackage(cl).replaceAll("\\.", "\\\\"));
        System.out.println("work.guigen.projects.demo.dao".replaceAll("\\.", "\\\\"));
    }

}
