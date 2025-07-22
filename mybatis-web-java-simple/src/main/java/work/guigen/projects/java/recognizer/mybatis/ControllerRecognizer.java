package work.guigen.projects.java.recognizer.mybatis;

import lombok.Getter;
import lombok.Setter;
import work.guigen.recognizer.JavaClassRecognizer;
import work.guigen.util.CaseUtils;

import java.util.Map;
import java.util.function.Function;

public class ControllerRecognizer extends JavaClassRecognizer {

    @Override
    public Function<Class<?>, String> getNewPackageName() {
        return cl -> getPackageHelper().getControllerPackageName(cl);
    }

    @Override
    public Function<Class<?>, String> getNewClassSimpleName() {
        return cl -> getPackageHelper().getControllerSimpleName(cl);
    }

    @Override
    public Map<String, String> appendValueMap(Class<?> clazz) {
        String findApi = getFindApi(clazz);
        String saveApi = getSaveApi(clazz);
        return Map.of(
                "findApi", findApi,
                "saveApi", saveApi
        );
    }

    /**
     * 这里后面看看怎么统一
     */
    public String getFindApi(Class<?> clazz) {
        return "/api/" + CaseUtils.camelToSnake(clazz.getSimpleName());
    }

    public String getSaveApi(Class<?> clazz) {
        return "/api/" + CaseUtils.camelToSnake(clazz.getSimpleName());
    }

    @Getter
    @Setter
    public String template = """
            package ${controllerPackageName};

            import org.springframework.web.bind.annotation.GetMapping;
            import org.springframework.web.bind.annotation.PostMapping;
            import org.springframework.web.bind.annotation.RestController;
            import ${entityPackageName}.${entitySimpleName};
            import ${servicePackageName}.${serviceSimpleName};


            import java.util.List;

            @RestController
            public class ${controllerSimpleName} {
                private final ${serviceSimpleName} service;

                public ${controllerSimpleName}(${serviceSimpleName} service) {
                    this.service = service;
                }

                /**
                 * 示例列表
                 */
                @GetMapping("${findApi}")
                public List<${entitySimpleName}> find(${entitySimpleName} e) {
                    return service.find(e);
                }

                /**
                 * 保存示例
                 */
                @PostMapping("${saveApi}")
                public ${entitySimpleName} save(${entitySimpleName} e) {
                    service.save(e);
                    return e;
                }

            }
            """;

}
