package work.guigen.projects.xml.generator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.util.PackageHelper;

public class GeneratorHelperTest {
    @Test
    public void test() {
        System.out.println(Element.class.getName());
        PackageHelper packageHelper = new PackageHelper();
        packageHelper.setEntityPackageSection("dtd");
        System.out.println(packageHelper.getSerializerPackageName(Element.class));
        Assertions.assertEquals(packageHelper.getSerializerPackageName(Element.class), "work.guigen.projects.xml.serializer");
    }

}
