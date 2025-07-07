package work.guigen.projects.util;

import java.util.Arrays;

public class PackageHelper {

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
     *
     * TODO 是否需要将clazz改为String类型的clazzName，适用于更多场景？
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

}
