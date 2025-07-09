package work.guigen.projects.xml.generator;

import io.micrometer.common.util.StringUtils;
import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.xml.generator.properties.XmlGeneratorConfiguration;

import java.io.File;

public class GeneratorHelper {

    /**
     * 后续有可能会改成类似spring的单例方式
     */
    @Getter
    @Setter
    private static XmlGeneratorConfiguration xmlGeneratorConfiguration = new XmlGeneratorConfiguration();

    /**
     * 获取serializer文件的相对（项目的）地址
     */
    public String getFileName(String packageName, String simpleName, boolean isMain) {
        // 获取配置
        String module = xmlGeneratorConfiguration.generatorProperties().getModule();
        String pathSplitter = xmlGeneratorConfiguration.generatorProperties().getPathSplitter();
        // 获取当前项目的绝对路径
        File file = new File("");
        System.out.println(file.getAbsolutePath());

        StringBuilder builder = new StringBuilder(file.getAbsolutePath()).append(pathSplitter);
        // 拼接模块
        if (StringUtils.isNotEmpty(module)) {
            builder.append(module).append(pathSplitter);
        }
        // 是在main还是在test文件夹下
        String mainOrTest = isMain ? "main" : "test";
        builder.append("src").append(pathSplitter)
                .append(mainOrTest).append(pathSplitter)
                .append("java").append(pathSplitter);
        // 拼接文件夹和类名
        builder.append(packageName.replaceAll("\\.", "\\\\"))
                .append("\\")
                .append(simpleName)
                .append(".java");
        return builder.toString();
    }

}
