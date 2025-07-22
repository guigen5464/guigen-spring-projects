package work.guigen.projects.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import work.guigen.projects.entity.ExampleD;
import work.guigen.projects.service.ExampleDService;

import java.util.List;
import java.util.Map;

@RestController
public class ExampleDController {
    private final ExampleDService service;

    public ExampleDController(ExampleDService service) {
        this.service = service;
    }

    /**
     * 示例列表
     */
    @GetMapping("/api/example_d")
    public Map<Object, Object> find(ExampleD e) {
        return Map.of("a", service.find(e));
    }

    /**
     * 保存示例
     */
    @PostMapping("/api/example_d")
    public ExampleD save(ExampleD e) {
        service.save(e);
        return e;
    }

}
