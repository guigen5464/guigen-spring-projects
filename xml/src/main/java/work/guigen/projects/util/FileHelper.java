package work.guigen.projects.util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * 后续可能会移到公共模块
 */
public class FileHelper {
    /**
     * 创建新文件
     * TODO 改成log打印方式
     *
     * @param fileName 完整文件名，包含路径
     */
    public void createNewFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            try {
                // 创建父级目录
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
//                System.out.println("要创建的文件路径是:" + fileName);
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * 将内容写入文件
     *
     * @param fileName 完整文件名，包含路径
     * @param content  要写入的内容
     */
    public void writeIntoFile(String fileName, String content) {
        writeIntoFile(new File(fileName), content);
    }

    public void writeIntoFile(File file, String content) {
        try (FileWriter fileWriter = new FileWriter(file)) {
            fileWriter.write(content);
            fileWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
