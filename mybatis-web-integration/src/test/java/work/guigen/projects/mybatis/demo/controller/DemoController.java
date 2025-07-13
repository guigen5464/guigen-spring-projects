package work.guigen.projects.mybatis.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import work.guigen.projects.mybatis.demo.entity.Demo;
import work.guigen.projects.mybatis.demo.service.DemoService;


import java.util.List;

@RestController
public class DemoController {
    private final DemoService service;

    public DemoController(DemoService service) {
        this.service = service;
    }

    /**
     * 示例列表
     */
    @GetMapping("/api/demo")
    public List<Demo> find(Demo e) {
        return service.find(e);
    }

    /**
     * 保存示例
     */
    @PostMapping("/api/demo")
    public Demo save(Demo e) {
        service.save(e);
        return e;
    }

}
