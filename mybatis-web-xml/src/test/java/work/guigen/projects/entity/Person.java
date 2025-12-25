package work.guigen.projects.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import work.guigen.projects.annotation.MapperExclude;
import work.guigen.projects.annotation.MapperInclude;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Person {
    @MapperInclude(isId = true)
    private Long id;
    private Integer age;
    private String name;
    @MapperExclude
    private String passwd;

}
