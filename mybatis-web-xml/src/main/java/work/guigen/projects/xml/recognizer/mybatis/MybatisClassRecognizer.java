package work.guigen.projects.xml.recognizer.mybatis;

import work.guigen.projects.util.FileHelper;
import work.guigen.projects.xml.dtd.XmlDocument;
import work.guigen.projects.xml.helper.mybatis.MybatisXmlDocumentHelper;

import java.io.File;

public class MybatisClassRecognizer {
    /**
     * 通过文件的绝对路径创建文件
     */
    public void createMapperFile(Class<?> clazz, String filePath) {
        MybatisXmlDocumentHelper helper = new MybatisXmlDocumentHelper();
        // 解析文件内容
        XmlDocument xmlDocument = helper.recognize(clazz);
        String content = xmlDocument.serialize();
        // 如果文件不存在的话创建文件
        new FileHelper().createNewFile(filePath);
        // 写入文件
        new FileHelper().writeIntoFile(filePath, content);
    }

    /**
     * 通过文件相对于项目的相对路径创建文件
     */
    public void createMapperFileByRelativePath(Class<?> clazz, String relativePath) {
        File file = new File("");
        String absoluteFilePath = file.getAbsolutePath() + "\\" + relativePath;
        createMapperFile(clazz, absoluteFilePath);
    }

    /**
     * 文件名字
     */
    public String getDefaultMapperFileName(Class<?> clazz) {
        return clazz.getSimpleName() + ".xml";
    }

    /**
     * 通过文件相对于模块的相对路径，获取文件的绝对路径
     *
     * @param relativePath 相对于模块的相对路径
     */
    public String getDefaultMapperFilePath(Class<?> clazz, String relativePath) {
        File projectFile = new File("");
        return projectFile.getAbsoluteFile()
                + "\\" + relativePath
                + "\\" + getDefaultMapperFileName(clazz);
    }

}
