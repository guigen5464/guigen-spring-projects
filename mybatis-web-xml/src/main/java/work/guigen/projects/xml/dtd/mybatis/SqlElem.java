package work.guigen.projects.xml.dtd.mybatis;

import lombok.NoArgsConstructor;
import work.guigen.projects.xml.dtd.*;

import java.util.List;

@NoArgsConstructor
public class SqlElem extends Element {

    public SqlElem(STag sTag, Content content, ETag eTag) {
        super(sTag, content, eTag);
    }

    public SqlElem(STag sTag, Content content) {
        super(sTag, content);
    }

    public SqlElem(EmptyElemTag emptyElemTag) {
        super(emptyElemTag);
    }


    public void setValue(String value) {
        setContent(new Content(List.of(new ContentElement(new CharData(value)))));
    }

    public String getValue() {
        makeSureNotNullContent();
        List<ContentElement> contentElements = getContentElements();
        if (!contentElements.isEmpty()) {
            DepthAware depthAware = contentElements.getFirst().getValue();
            if (depthAware instanceof CharData bean) {
                return bean.getValue();
            }
        }
        return null;
    }

}
