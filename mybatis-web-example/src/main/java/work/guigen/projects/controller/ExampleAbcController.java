package work.guigen.projects.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import work.guigen.projects.entity.ExampleAbc;
import work.guigen.projects.service.ExampleAbcService;

import java.util.List;

@RestController
public class ExampleAbcController {
    private final ExampleAbcService service;

    public ExampleAbcController(ExampleAbcService service) {
        this.service = service;
    }

    /**
     * 示例列表
     */
    @GetMapping("/api/example_abc")
    public List<ExampleAbc> find(ExampleAbc e) {
        return service.find(e);
    }

    /**
     * 保存示例
     */
    @PostMapping("/api/example_abc")
    public ExampleAbc save(ExampleAbc e) {
        service.save(e);
        return e;
    }

}
