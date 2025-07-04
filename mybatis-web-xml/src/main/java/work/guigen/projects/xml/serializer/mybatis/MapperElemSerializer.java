package work.guigen.projects.xml.serializer.mybatis;

import work.guigen.projects.xml.dtd.mybatis.MapperElem;
import work.guigen.projects.xml.serializer.ElementSerializer;

import java.util.List;

public class MapperElemSerializer extends ElementSerializer {

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(MapperElem.class);
    }

}
