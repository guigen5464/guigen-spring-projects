package work.guigen.projects.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import work.guigen.projects.demo.entity.ExampleC;
import work.guigen.projects.demo.service.ExampleCService;


import java.util.List;

@RestController
public class ExampleCController {
    private final ExampleCService service;

    public ExampleCController(ExampleCService service) {
        this.service = service;
    }

    /**
     * 示例列表
     */
    @GetMapping("/api/example_c")
    public List<ExampleC> find(ExampleC e) {
        return service.find(e);
    }

    /**
     * 保存示例
     */
    @PostMapping("/api/example_c")
    public ExampleC save(ExampleC e) {
        service.save(e);
        return e;
    }

}
