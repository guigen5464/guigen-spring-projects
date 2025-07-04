package work.guigen.projects.xml.generator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import work.guigen.projects.util.PackageHelper;
import work.guigen.projects.xml.dtd.Element;

public class GeneratorHelperTest {
    @Test
    public void test() {
        System.out.println(Element.class.getName());
        System.out.println(new PackageHelper().getSerializerPackage(Element.class, "dtd"));
        System.out.println(new PackageHelper().getSerializerPackage(Element.class, "work"));
        System.out.println(new PackageHelper().getSerializerPackage(Element.class, "projects"));
        Assertions.assertEquals(new PackageHelper().getSerializerPackage(Element.class, "dtd"), "work.guigen.projects.xml.serializer");
        Assertions.assertEquals(new PackageHelper().getSerializerPackage(Element.class, "work"), "serializer.guigen.projects.xml.dtd");
        Assertions.assertEquals(new PackageHelper().getSerializerPackage(Element.class, "projects"), "work.guigen.serializer.xml.dtd");
    }

}
