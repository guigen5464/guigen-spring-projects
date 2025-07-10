package work.guigen.projects.xml.serializer;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.CharData;
import work.guigen.projects.xml.serializer.util.PrettyPrintHelper;

import java.util.List;

public class CharDataSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        CharData value = (CharData) bean;
        StringBuilder builder = new StringBuilder();
        if (value.getValue() != null) {
            PrettyPrintHelper prettyPrintHelper = new PrettyPrintHelper();
            if (SerializeProperties.prettyPrint && !SerializeProperties.noLineBreakBetweenTags) {
                // TODO 字符串需要考虑在开始和结束标签中只有
                String indentString = prettyPrintHelper.getIndentString(value);
                String[] values = value.getValue().split("\n");
                for (String s : values) {
                    builder.append(indentString)
                            .append(s)
                            .append("\n");
                }
            } else {
                builder.append(value.getValue());
            }
        }
        return builder.toString();
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(CharData.class);
    }

}
