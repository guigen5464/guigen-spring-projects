package work.guigen.projects.xml.generator.properties;

import lombok.Data;
import work.guigen.projects.annotation.Unstable;

@Data
@Unstable
public class XmlGeneratorProperties {
    public String module;

    /**
     * windows用"\"作为文件路径的划分符
     */
    public String pathSplitter;

}
