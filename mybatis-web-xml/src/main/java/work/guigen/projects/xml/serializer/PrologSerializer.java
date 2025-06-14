package work.guigen.projects.xml.serializer;

import work.guigen.projects.xml.dtd.Prolog;

public class PrologSerializer implements BeanSerializer<Prolog> {

    @Override
    public String serialize(Prolog bean) {
        StringBuilder builder = new StringBuilder();
        builder.append("<?xml");
        // 附加version、encoding属性
        if (bean.getVersion() != null) {
            builder.append(" version=\"")
                    .append(bean.getVersion())
                    .append("\"");
        }
        if (bean.getEncoding() != null) {
            builder.append(" encoding=\"")
                    .append(bean.getEncoding())
                    .append("\"");
        }
        builder.append(" ?>");
        return builder.toString();
    }

}
