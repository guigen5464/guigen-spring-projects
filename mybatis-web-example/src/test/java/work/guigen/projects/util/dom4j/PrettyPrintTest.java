//package work.guigen.projects.util.dom4j;
//
//import org.dom4j.Document;
//import org.dom4j.DocumentHelper;
//import org.dom4j.Element;
//import org.dom4j.io.OutputFormat;
//import org.dom4j.io.XMLWriter;
//import org.junit.jupiter.api.Test;
//
//import java.io.IOException;
//
//public class PrettyPrintTest {
//    @Test
//    public void testPrettyPrint() {
////        StringWriter stringWriter = new StringWriter();
////        stringWriter.write();
//        try {
//            OutputFormat format = OutputFormat.createPrettyPrint();
//            XMLWriter xmlWriter = new XMLWriter(format);
//            xmlWriter.write(createDocument());
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public Document createDocument() {
//        Document document = DocumentHelper.createDocument();
//        Element root = document.addElement("root");
//
//        Element author1 = root.addElement("author")
//                .addAttribute("name", "James")
//                .addAttribute("location", "UK")
//                .addText("James Strachan");
//
//        Element author2 = root.addElement("author")
//                .addAttribute("name", "Bob")
//                .addAttribute("location", "US")
//                .addText("Bob McWhirter");
//
//        return document;
//    }
//
//}