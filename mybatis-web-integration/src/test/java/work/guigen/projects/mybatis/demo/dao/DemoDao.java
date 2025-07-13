package work.guigen.projects.mybatis.demo.dao;

import org.apache.ibatis.annotations.Mapper;
import work.guigen.projects.dao.BaseDao;
import work.guigen.projects.mybatis.demo.entity.Demo;

/**
 * 
 */
@Mapper
public interface DemoDao extends BaseDao<Demo> {

}
