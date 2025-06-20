package work.guigen.projects.xml.serializer;

import work.guigen.projects.xml.dtd.Content;
import work.guigen.projects.xml.dtd.ContentElement;
import work.guigen.projects.xml.serializer.util.PrettyPrintHelper;

import java.util.List;

public class ContentSerializer implements BeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        Content value = (Content) bean;
        StringBuilder builder = new StringBuilder();
        if (value.getContentElements() != null) {
            List<ContentElement> contentElements = value.getContentElements();
            for (int i = 0; i < contentElements.size(); i++) {
//                if (SerializeProperties.prettyPrint) {
//                    builder.append("\n");
//                }
                ContentElement item = contentElements.get(i);
//                String indentString = new PrettyPrintHelper().getIndentString(item.getElement());
//                // 美化打印。添加缩进
//                if (SerializeProperties.prettyPrint) {
//                    builder.append(indentString);
//                }
                builder.append(serializeField(item));
                // 最后一行数据不加换行
//                if (i != contentElements.size() - 1) {
//                if (SerializeProperties.prettyPrint) {
//                    builder.append("\n");
//                }
//                }
            }
        }
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(Content.class);
    }

}
