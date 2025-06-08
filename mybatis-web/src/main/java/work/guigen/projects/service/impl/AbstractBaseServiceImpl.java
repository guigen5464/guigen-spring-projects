package work.guigen.projects.service.impl;

import org.springframework.stereotype.Service;
import work.guigen.projects.dao.BaseDao;
import work.guigen.projects.service.BaseService;

import java.io.Serializable;
import java.util.List;

/**
 * @author guigen5464
 * @since 1.0.0
 */
@Service
public abstract class AbstractBaseServiceImpl<T, DAO extends BaseDao<T>> implements BaseService<T> {

    public abstract DAO getDao();

    @Override
    public T getOne(Serializable id) {
        return getDao().getOne(id);
    }

    @Override
    public List<T> find(T t) {
        List<T> list = getDao().find(t);
        return postFind(t, list);
    }

    @Override
    public void save(T t) {
        getDao().save(t);
    }

    @Override
    public void saveWithId(T t) {
        getDao().saveWithId(t);
    }

    @Override
    public void update(T e) {
        getDao().update(e);
    }

    @Override
    public void delete(Serializable id) {
        getDao().delete(id);
    }

    public List<T> postFind(T t, List<T> list) {
        return list;
    }

}
