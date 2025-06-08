package work.guigen.projects.dao;

import org.apache.ibatis.annotations.Param;

import java.io.Serializable;
import java.util.List;

/**
 * @author guigen5464
 * @since 1.0.0
 */
public interface BaseDao<T> {

    /**
     * 根据id查询对象
     */
    T getOne(@Param("id") Serializable id);

    /**
     * 根据条件查询
     */
    List<T> find(@Param("e") T e);

    /**
     * 保存对象
     */
    void save(@Param("e") T e);

    /**
     * 保存对象（包含自增id)
     */
    void saveWithId(@Param("e") T e);

    /**
     * 更新对象
     */
    void update(@Param("e") T e);

    /**
     * 根据id删除对象
     */
    void delete(@Param("id") Serializable id);

}
