package work.guigen.projects.xml.dtd;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * mybatis xml用一些常用的xstream、jackson不太容易改，因为不是完全适配
 * 所以干脆自己写了
 *
 * 是很简单版本的，少了不少字段、结构
 * 以后如果需要的话再补
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class XmlDocument {
    private Prolog prolog;
    private Element element;
    private List<Misc> miscList;

}
