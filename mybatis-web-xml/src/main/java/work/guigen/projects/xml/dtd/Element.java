package work.guigen.projects.xml.dtd;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import work.guigen.projects.xml.annotation.Serializer;
import work.guigen.projects.xml.serializer.BeanSerializer;
import work.guigen.projects.xml.serializer.ElementSerializer;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

/**
 * <pre>
 * element	   ::=   	EmptyElemTag
 *                      | STag content ETag
 * </pre>
 */
@Data
@ToString(exclude = "depth")
@NoArgsConstructor
@Serializer(serializer = ElementSerializer.class)
public class Element implements DepthAware {

    /**
     * start tag
     */
    private STag sTag;
    private Content content;
    /**
     * end tag
     */
    private ETag eTag;

    /**
     * 无内容标签
     */
    private EmptyElemTag emptyElemTag;

    /**
     * 层级，用于美化打印。
     * 比如在第3层，前面加三个缩进
     */
    private int depth = 0;

    public Element(STag sTag, Content content, ETag eTag) {
        this.sTag = sTag;
        this.content = content;
        this.eTag = eTag;
    }

    public Element(STag sTag, Content content) {
        this.sTag = sTag;
        this.content = content;
    }

    public Element(EmptyElemTag emptyElemTag) {
        this.emptyElemTag = emptyElemTag;
    }

    /**
     * 生成sTag对应的eTag
     */
    public Element withETag() {
        if (sTag != null) {
            eTag = new ETag(sTag.getName());
        }
        return this;
    }

    /**
     * TODO 这里还是建议写一个类似lombok的通过注解生成代码的方法
     * <p>
     * 注解要添加一个参数，如果默认的比如new的方式不行的话，就采用constructor中的第一个，或者newInstance?
     * <p>
     * 再写一个类似lombok的Intellij IDEA插件
     */
    public void makeSureNotNullContent() {
        if (content == null) {
            content = new Content();
        }
    }

    public void makeSureNotNullSTag() {
        if (sTag == null) {
            sTag = new STag();
        }
    }

    public void makeSureNotNullEmptyElemTag() {
        if (emptyElemTag == null) {
            emptyElemTag = new EmptyElemTag();
        }
    }

    /**
     * 默认情况下属性包含在sTag里面
     * 如果要包含在emptyElemTag里，需要覆写useEmptyElemTag()方法
     */
    public List<Attribute> getAttributes() {
        if (!useEmptyElemTag()) {
            // 这里其实调用的次数有些多，说不定考虑改成创建的时候初始化
            // 但是其实消耗的性能不大，而且从结构上看现在比较好。可能不改更好一些
            makeSureNotNullSTag();
            getSTag().makeSureNotNullAttributes();
            return getSTag().getAttributes();
        } else {
            makeSureNotNullEmptyElemTag();
            getEmptyElemTag().makeSureNotNullAttributes();
            return getEmptyElemTag().getAttributes();
        }
    }

    public boolean useEmptyElemTag() {
        return false;
    }

    public Attribute getAttribute(Class<? extends Attribute> clazz) {
        for (Attribute attribute : getAttributes()) {
            if (attribute.getClass().equals(clazz)) {
                return attribute;
            }
        }
        return null;
    }

    public void setAttribute(Class<? extends Attribute> clazz, String value) {
        Attribute attribute = getAttribute(clazz);
        if (attribute != null) {
            attribute.setValue(value);
        } else {
            try {
                Attribute attr = clazz.getConstructor().newInstance();
                attr.setValue(value);
                getAttributes().add(attr);
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException |
                     NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * 没做是否是同一类型的校验。比如如果已经存在一个IdAttribute，仍然可以添加另一个IdAttribute
     */
    public void addAttribute(Attribute attribute) {
        getAttributes().add(attribute);
    }

    public List<ContentElement> getContentElements() {
        makeSureNotNullContent();
        getContent().makeSureNotNullContentElements();
        return getContent().getContentElements();
    }

    public void addContentItem(DepthAware e) {
        getContentElements().add(new ContentElement(e));
    }

    public void setElements(List<Element> elements) {
        List<ContentElement> contentElements = getContentElements();
        contentElements.clear();
        if (elements != null) {
            for (Element element : elements) {
                contentElements.add(new ContentElement(element));
            }
        }
    }

    public void addElements(List<Element> elements) {
        List<ContentElement> contentElements = getContentElements();
        if (elements != null) {
            for (Element element : elements) {
                contentElements.add(new ContentElement(element));
            }
        }
    }

    public String serialize() {
        Serializer serializer = this.getClass().getAnnotation(Serializer.class);
        if (serializer != null) {
            try {
                Class<? extends BeanSerializer>[] valueSerializerClasses = serializer.serializer();
                StringBuilder builder = new StringBuilder();
                for (Class<? extends BeanSerializer> valueSerializerClass : valueSerializerClasses) {
                    BeanSerializer valueSerializer = valueSerializerClass.getDeclaredConstructor().newInstance();
                    builder.append(valueSerializer.serialize(this));
                }
                return builder.toString();
            } catch (NoSuchMethodException | InvocationTargetException | InstantiationException |
                     IllegalAccessException e) {
                throw new IllegalArgumentException(e);
            }
        }
        return null;
    }

}
