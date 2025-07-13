package work.guigen.projects.service.impl;

import lombok.Getter;
import org.springframework.stereotype.Service;
import work.guigen.projects.dao.ExampleDDao;
import work.guigen.projects.entity.ExampleD;
import work.guigen.projects.service.ExampleDService;
import work.guigen.projects.service.impl.AbstractBaseServiceImpl;

/**
 * 
 */
@Service
public class ExampleDServiceImpl extends AbstractBaseServiceImpl<ExampleD, ExampleDDao> implements ExampleDService {
    @Getter
    private final ExampleDDao dao;

    public ExampleDServiceImpl(ExampleDDao dao) {
        this.dao = dao;
    }

}
