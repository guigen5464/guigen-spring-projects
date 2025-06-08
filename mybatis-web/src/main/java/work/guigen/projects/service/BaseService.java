package work.guigen.projects.service;

import java.io.Serializable;
import java.util.List;

/**
 * @author guigen5464
 * @since 1.0.0
 */
public interface BaseService<T> {

    /**
     * 根据id查询对象
     */
    T getOne(Serializable id);

    /**
     * 根据条件查询
     */
    List<T> find(T e);

    /**
     * 保存对象
     */
    void save(T e);

    /**
     * 保存对象（包含自增id)
     */
    void saveWithId(T e);

    /**
     * 更新对象
     */
    void update(T e);

    /**
     * 根据id删除对象
     */
    void delete(Serializable id);

}
