//package work.guigen.projects.util.helper;
//
//import org.dom4j.Document;
//import org.dom4j.io.OutputFormat;
//import org.dom4j.io.XMLWriter;
//
//import java.io.IOException;
//import java.io.StringWriter;
//
//public class Dom4jHelper {
//    /**
//     * 返回美化后的xml格式
//     *
//     * @return 美化后的xml
//     */
//    public String asPrettyXml(Document document) {
//        OutputFormat prettyFormat = OutputFormat.createPrettyPrint();
//        try (StringWriter stringWriter = new StringWriter()) {
//            XMLWriter xmlWriter = new XMLWriter(stringWriter, prettyFormat);
//            xmlWriter.write(document);
//            xmlWriter.close();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//}
