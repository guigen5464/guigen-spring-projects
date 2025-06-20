package work.guigen.projects.xml.generator;

import io.micrometer.common.util.StringUtils;

import java.io.File;
import java.util.Arrays;

public class GeneratorHelper {

    /**
     * 根据类生成对应的其他包的packageName。示例
     * <pre>
     * 类的package是
     *      work.guigen.projects.xml.dtd.mybatis
     * 结果获得的package可能是
     *      work.guigen.projects.xml.serializer.mybatis
     * </pre>
     * <p>
     * 这里是从后往前数的，默认修改最后一级
     * 比如
     * com.abc.com.test.eee
     * 如果要修改.com的话，默认只修改最后一个
     * com.abc.xyz.test.eee
     * <p>
     */
    public String getCorrespondingPackage(Class<?> clazz, String currentPackageHierarchy, String newPackageHierarchy) {
        String packageName = clazz.getPackageName();
        String[] packageNames = packageName.split("\\.");
        String[] newPackageNames = Arrays.copyOf(packageNames, packageNames.length);
        boolean matched = false;
        for (int i = newPackageNames.length - 1; i >= 0; i--) {
            if (!matched) {
                String hierarchy = newPackageNames[i];
                if (hierarchy.equals(currentPackageHierarchy)) {
                    newPackageNames[i] = newPackageHierarchy;
                    matched = true;
                }
            }
        }
        if (!matched) {
            return packageName;
        }
        return String.join(".", newPackageNames);
    }

    /**
     * 常用的几个地址
     */
    public String getHelperPackage(Class<?> clazz, String currentPackageHierarchy) {
        return getCorrespondingPackage(clazz, currentPackageHierarchy, "helper");
    }

    /**
     * 常用的几个地址
     */
    public String getSerializerPackage(Class<?> clazz, String currentPackageHierarchy) {
        return getCorrespondingPackage(clazz, currentPackageHierarchy, "serializer");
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
