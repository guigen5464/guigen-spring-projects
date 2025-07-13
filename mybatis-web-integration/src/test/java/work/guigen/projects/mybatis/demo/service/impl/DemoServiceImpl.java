package work.guigen.projects.mybatis.demo.service.impl;

import lombok.Getter;
import org.springframework.stereotype.Service;
import work.guigen.projects.mybatis.demo.dao.DemoDao;
import work.guigen.projects.mybatis.demo.entity.Demo;
import work.guigen.projects.mybatis.demo.service.DemoService;
import work.guigen.projects.service.impl.AbstractBaseServiceImpl;

/**
 * 
 */
@Service
public class DemoServiceImpl extends AbstractBaseServiceImpl<Demo, DemoDao> implements DemoService {
    @Getter
    private final DemoDao dao;

    public DemoServiceImpl(DemoDao dao) {
        this.dao = dao;
    }

}
