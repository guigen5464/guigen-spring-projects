package work.guigen.projects.xml.helper.mybatis;

import work.guigen.projects.xml.dtd.mybatis.IdElem;

import java.lang.reflect.Field;
import java.util.List;

public class IdElemHelper extends ResultFieldElemHelper {
//    public IdElem createDefault() {
//        IdElem value = new IdElem();
//
//        return value;
//    }

    /**
     * 根据类的注解识别id字段
     */
    public IdElem recognizeIdElem(Class<?> clazz) {
        List<Field> resultFields = recognizeMapperFields(clazz);
        return recognizeIdElemByFields(resultFields);
    }

}
