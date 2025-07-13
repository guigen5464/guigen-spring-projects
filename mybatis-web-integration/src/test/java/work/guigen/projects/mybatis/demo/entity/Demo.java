package work.guigen.projects.mybatis.demo.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Demo {
    private Long id;
    private String name;
    private Integer age;
    private Integer sex;
    private Date createTime;

}
