package work.guigen.projects.xml.recognizer.mybatis;

import org.apache.commons.lang3.StringUtils;
import work.guigen.projects.util.FileHelper;
import work.guigen.projects.xml.dtd.XmlDocument;
import work.guigen.projects.xml.helper.mybatis.MybatisXmlDocumentHelper;

import java.io.File;

public class MybatisClassRecognizer {

    /**
     * @param absoluteFilePath 文件绝对路径。 如 "D:\\test\abc\test-project\module1\src\main\resources\mapper\Abc.xml"
     */
    public void createMapperFileByAbsolutePath(Class<?> clazz, String absoluteFilePath) {
        MybatisXmlDocumentHelper helper = new MybatisXmlDocumentHelper();
        // 解析文件内容
        XmlDocument xmlDocument = helper.recognize(clazz);
        String content = xmlDocument.serialize();
        // 如果文件不存在的话创建文件
        new FileHelper().createNewFile(absoluteFilePath);
        // 写入文件
        new FileHelper().writeIntoFile(absoluteFilePath, content);
    }

    /**
     * @param relativePath 文件相对于模块的相对路径。如 "module1\src\main\resources\mapper\Abc.xml"
     */
    public void createMapperFileByRelativePath(Class<?> clazz, String relativePath) {
        File file = new File("");
        String absoluteFilePath = file.getAbsolutePath() + "\\" + relativePath;
        createMapperFileByAbsolutePath(clazz, absoluteFilePath);
    }

    /**
     * 通过clazz在默认位置创建mapper文件
     * 这个更像是业务方法
     * NOTE 由于多模块中junit中直接将模块作为工作目录，所以junit中module需要设置为null或空字符串
     */
    public void createMapperFileByDefaultPath(Class<?> clazz, String module) {
        String relativePath;
        String defaultRelativePath = "src\\main\\resources\\mapper";
        if (StringUtils.isNotBlank(module)) {
            relativePath = module + "\\" + defaultRelativePath;
        } else {
            relativePath = defaultRelativePath;
        }
        String defaultMapperFilePath = getDefaultMapperFilePath(clazz, relativePath);
        createMapperFileByAbsolutePath(clazz, defaultMapperFilePath);
    }

    /**
     * 通过文件相对于模块的相对路径，获取文件的绝对路径
     *
     * @param relativeParentPath 文件所在目录相对于模块的相对路径，如 “src\main\resources\mapper”
     */
    public String getDefaultMapperFilePath(Class<?> clazz, String relativeParentPath) {
        File projectFile = new File("");
        return projectFile.getAbsoluteFile()
                + "\\" + relativeParentPath
                + "\\" + getDefaultMapperFileName(clazz);
    }

    /**
     * 文件名字
     */
    public String getDefaultMapperFileName(Class<?> clazz) {
        return clazz.getSimpleName() + ".xml";
    }

}
