package work.guigen.projects.service.impl;

import lombok.Getter;
import org.springframework.stereotype.Service;
import work.guigen.projects.dao.ExampleAbcDao;
import work.guigen.projects.entity.ExampleAbc;
import work.guigen.projects.service.ExampleAbcService;

/**
 * 示例service
 *
 * @author guigen
 * @since 1.0.0
 */
@Service
public class ExampleAbcServiceImpl extends AbstractBaseServiceImpl<ExampleAbc, ExampleAbcDao> implements ExampleAbcService {
    @Getter
    private final ExampleAbcDao dao;

    public ExampleAbcServiceImpl(ExampleAbcDao dao) {
        this.dao = dao;
    }

}
