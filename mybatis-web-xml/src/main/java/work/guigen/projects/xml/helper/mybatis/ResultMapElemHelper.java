package work.guigen.projects.xml.helper.mybatis;

import org.apache.commons.lang3.StringUtils;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.projects.xml.dtd.mybatis.ResultMapElem;
import work.guigen.projects.xml.recognizer.mybatis.MybatisClassRecognizer;

import java.util.List;

public class ResultMapElemHelper {
    public ResultMapElem create(String id, Class<?> clazz) {
        String type = clazz == null ? null : clazz.getName();
        return new ResultMapElem(id, type);
    }

    public ResultMapElem recognize(String id, Class<?> clazz) {
        if (clazz == null) {
            throw new IllegalArgumentException("clazz 变量不能为null.");
        }
        ResultMapElem resultMapElem = create(id, clazz);
        List<Element> fieldElems = new MybatisClassRecognizer().recognizeIdElemAndFieldElems(clazz);
        resultMapElem.setElements(fieldElems);
        return resultMapElem;
    }

    /**
     * 通过类识别对应mapper文件中 ResultMap的部分
     */
    public ResultMapElem recognize(Class<?> clazz) {
        return recognize(getDefaultResultMapName(clazz), clazz);
    }

    /**
     * 获取默认的resultMap名字
     */
    public String getDefaultResultMapName(Class<?> clazz) {
        if (clazz == null) {
            return null;
        }
        return StringUtils.uncapitalize(clazz.getSimpleName()) + "ResultMap";
    }


}
