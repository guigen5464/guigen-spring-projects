package work.guigen.projects.configuration;

/**
 * 后续可能会改成使用spring starter注入的方式
 */
public class MapperConfiguration {
    public MapperProperties mapperProperties() {
        return new MapperProperties();
    }

    public SelectSqlProperties selectSqlProperties() {
        return new SelectSqlProperties();
    }

}
