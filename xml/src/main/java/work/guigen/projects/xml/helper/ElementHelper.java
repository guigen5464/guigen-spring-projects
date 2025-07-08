package work.guigen.projects.xml.helper;

import work.guigen.projects.xml.dtd.Element;

import java.util.ArrayList;
import java.util.List;

/**
 * 有考虑抽象出来一个接口的想法。
 * 以后接口放在一个统一类里面，后面直接调用统一类。方便用户继承接口实现自己的方法
 */
public class ElementHelper {
//    public Element createDefault() {
//        Element value = new Element();
//
//        return value;
//    }

    /**
     * EmptyElemTagHelper：略。暂时没实现这个的需求，就没写
     */
    public String toString(Element element) {
        if(element==null){
            return null;
        }
        List<String> values = new ArrayList<>();
        if (element.getSTag() != null) {
            values.add(element.getSTag().toString());
        }
        if (element.getContent() != null) {
            values.add(element.getContent().toString());
        }
        if (element.getETag() != null) {
            values.add(element.getETag().toString());
        }
        if (element.getEmptyElemTag() != null) {
            values.add(element.getEmptyElemTag().toString());
        }
        String[] stringValues = values.toArray(new String[0]);
        return element.getClass().getSimpleName() + "(" + String.join(",", stringValues) + ")";
    }

}
