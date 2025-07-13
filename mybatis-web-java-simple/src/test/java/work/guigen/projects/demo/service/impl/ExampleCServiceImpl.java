package work.guigen.projects.demo.service.impl;

import lombok.Getter;
import org.springframework.stereotype.Service;
import work.guigen.projects.demo.dao.ExampleCDao;
import work.guigen.projects.demo.entity.ExampleC;
import work.guigen.projects.demo.service.ExampleCService;
import work.guigen.projects.service.impl.AbstractBaseServiceImpl;

/**
 *
 */
@Service
public class ExampleCServiceImpl extends AbstractBaseServiceImpl<ExampleC, ExampleCDao> implements ExampleCService {
    @Getter
    private final ExampleCDao dao;

    public ExampleCServiceImpl(ExampleCDao dao) {
        this.dao = dao;
    }

}
