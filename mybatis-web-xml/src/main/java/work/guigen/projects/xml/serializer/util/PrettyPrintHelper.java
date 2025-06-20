package work.guigen.projects.xml.serializer.util;

import work.guigen.projects.xml.dtd.DepthAware;
import work.guigen.projects.xml.serializer.SerializeProperties;

public class PrettyPrintHelper {

    /**
     * 获取要添加在当前一行的缩进
     */
    public String getIndentString(DepthAware item) {
        StringBuilder indentBuilder = new StringBuilder();
        if (item != null) {
            for (int i = 0; i < item.getDepth(); i++) {
                indentBuilder.append(SerializeProperties.indentString);
            }
        }
        return indentBuilder.toString();
    }

}
