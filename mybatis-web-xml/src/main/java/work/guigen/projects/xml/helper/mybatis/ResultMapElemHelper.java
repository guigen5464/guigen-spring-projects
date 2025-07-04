package work.guigen.projects.xml.helper.mybatis;

import org.apache.commons.lang3.StringUtils;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.projects.xml.dtd.mybatis.IdElem;
import work.guigen.projects.xml.dtd.mybatis.ResultElem;
import work.guigen.projects.xml.dtd.mybatis.ResultMapElem;

import java.lang.reflect.Field;
import java.util.ArrayList;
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
        List<Element> fieldElems = new ResultMapElemHelper().recognizeIdElemAndFieldElems(clazz);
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


    /**
     * 根据类的注解识别id字段
     */
    public List<Element> recognizeIdElemAndFieldElems(Class<?> clazz) {
        List<Element> fieldElements = new ArrayList<>();
        // 识别需要的字段
        List<Field> resultFields = new ResultFieldElemHelper().recognizeMapperFields(clazz);
        // id字段
        IdElem idElem = new IdElemHelper().recognizeIdElemByFields(resultFields);
        if (idElem != null) {
            fieldElements.add(idElem);
        }
        // result字段
        List<ResultElem> resultElems = new ResultElemHelper().recognizeResultElemsByFields(resultFields);
        fieldElements.addAll(resultElems);
        return fieldElements;
    }


}
