package work.guigen.projects.xml;

import org.apache.commons.lang3.StringUtils;
import work.guigen.projects.xml.generator.DtdClassGenerator;

public class DtdClassGeneratorMain {
    public static void main(String[] args) {
        // parameter to modify
        String clazzSimpleName = StringUtils.capitalize("ResultField") + "Elem";
        boolean isMybatis = true;
//        String clazzSimpleName = "CharData";
//        boolean isMybatis = false;
        String comment = """
                /**
                 *
                 */""";
        String packageName = isMybatis ? "work.guigen.projects.xml.dtd.mybatis" : "work.guigen.projects.xml.dtd";
//        String comment = """
//                /**
//                 * (markupdecl | DeclSep)*
//                 */""";
        new DtdClassGenerator().generateClass(clazzSimpleName, packageName, comment);
    }

}
