package work.guigen.projects.xml.helper.mybatis;

import io.micrometer.common.util.StringUtils;
import lombok.Getter;
import lombok.Setter;
import work.guigen.projects.xml.dtd.mybatis.InsertElem;
import work.guigen.projects.xml.dtd.mybatis.MapperElem;
import work.guigen.projects.xml.dtd.mybatis.ResultMapElem;
import work.guigen.projects.xml.dtd.mybatis.SelectElem;
import work.guigen.util.CaseUtils;
import work.guigen.util.PackageHelper;

public class MapperElemHelper {

    public MapperElem recognize(Class<?> clazz) {
        String namespace = getDefaultDaoName(clazz, clazzHierarchy, daoHierarchy);
        return recognize(clazz, namespace);
    }

    public MapperElem recognize(Class<?> clazz, String namespace) {
        MapperElem mapperElem = new MapperElem(namespace);
        // resultMap
        ResultMapElem resultMapElem = new ResultMapElemHelper().recognize(clazz);
        mapperElem.addResultMap(resultMapElem);
        // select
        SelectElem findSelectElem = new SelectElemHelper().recognizeFind(clazz);
        SelectElem getOneSelectElem = new SelectElemHelper().recognizeGetOne(clazz);
        mapperElem.addSelect(findSelectElem);
        mapperElem.addSelect(getOneSelectElem);
        // insert
        InsertElem saveElem = new InsertElemHelper().recognizeSave(clazz);
        mapperElem.addInsert(saveElem);
        InsertElem saveWithIdElem = new InsertElemHelper().recognizeSaveWithId(clazz);
        mapperElem.addInsert(saveWithIdElem);
        return mapperElem;
    }

    /**
     * 根据类获取默认的表格名称
     */
    public String getDefaultTableName(Class<?> clazz) {
        return CaseUtils.camelToSnake(clazz.getSimpleName());
    }

    public void checkClazzNotNull(Class<?> clazz) {
        if (clazz == null) {
            throw new IllegalArgumentException("clazz 不能为空");
        }
    }

    public String getDefaultDaoName(Class<?> clazz, String clazzHierarchy, String daoHierarchy) {
        String daoPackage = new PackageHelper().getCorrespondingPackage(clazz, clazzHierarchy, daoHierarchy);
        String defaultDaoSimpleName = getDefaultDaoSimpleName(clazz);
        return StringUtils.isBlank(daoPackage)
                ? defaultDaoSimpleName
                : daoPackage + "." + defaultDaoSimpleName;
    }

    public String getDefaultDaoSimpleName(Class<?> clazz) {
        return clazz.getSimpleName() + "Dao";
    }

    @Getter
    @Setter
    private String clazzHierarchy = "entity";
    @Getter
    @Setter
    private String daoHierarchy = "dao";

}
