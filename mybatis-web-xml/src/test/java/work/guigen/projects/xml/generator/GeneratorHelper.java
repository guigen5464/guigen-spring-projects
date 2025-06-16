package work.guigen.projects.xml.generator;

import io.micrometer.common.util.StringUtils;

import java.io.File;
import java.util.Arrays;

public class GeneratorHelper {
    /**
     * 根据类生成对应的其他包的packageName。示例
     * <pre>
     * 类的package是
     *      work.guigen.projects.xml.dtd
     * 结果获得的package可能是
     *      work.guigen.projects.xml.helper
     *      或
     *      work.guigen.projects.xml.serializer
     * </pre>
     */
    public String getCorrespondingPackage(Class<?> clazz, String packageName) {
        return getParentPackage(clazz) + "." + packageName;
    }

    /**
     * 获取父级的package。
     * 不是class对应的package
     * to add 这里实际没对package的长度进行判断。不过不是正式的主要代码，以后如果转到main里面再改
     */
    public String getParentPackage(Class<?> clazz) {
        String[] splitClazzName = clazz.getName().split("\\.");
        // 不复制数组的最后一条数据（在这里是dtd）
        String[] parentPackage = Arrays.copyOf(splitClazzName, splitClazzName.length - 2);
        return String.join(".", parentPackage);
    }

    /**
     * 常用的几个地址
     */
    public String getHelperPackage(Class<?> clazz) {
        return getCorrespondingPackage(clazz, "helper");
    }

    /**
     * 常用的几个地址
     */
    public String getSerializerPackage(Class<?> clazz) {
        return getCorrespondingPackage(clazz, "serializer");
    }

    /**
     * 获取serializer文件的相对（项目的）地址
     */
    public String getFileName(String packageName, String simpleName, boolean isMain) {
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

    public String module = "mybatis-web-xml";

    /**
     * windows用"\"作为文件路径的划分符
     */
    public String pathSplitter = "\\";

}
