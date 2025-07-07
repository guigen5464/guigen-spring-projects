package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.ContentElementSerializer;

/**
 *
 */
@Data
@NoArgsConstructor
@Serializer(serializer = ContentElementSerializer.class)
public class ContentElement {
    /**
     * 未使用。后面可能改成CharData类型。
     * 只是作为一个其他参数的例子
     */
//    private CharData charData;
//    private Element element;
//
//    public ContentElement(Element element) {
//        this.element = element;
////        value = element;
//    }
//
//    public ContentElement(CharData charData) {
//        this.charData = charData;
////        value = charData;
//    }

    private DepthAware value;

    public ContentElement(DepthAware value) {
        this.value = value;
    }

}

