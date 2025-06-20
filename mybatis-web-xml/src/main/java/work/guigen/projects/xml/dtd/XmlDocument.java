package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * mybatis xml用一些常用的xstream、jackson不太容易改，因为不是完全适配
 * 所以干脆自己写了
 * <p>
 * 是很简单版本的，少了不少字段、结构
 * 以后如果需要的话再补
 */
@Data
@NoArgsConstructor
public class XmlDocument {
    private Prolog prolog;
    private Element element;
    private List<Misc> miscList;

}
