package work.guigen.projects.xml.serializer;

import work.guigen.io.DefaultBeanSerializer;
import work.guigen.projects.xml.dtd.CharData;
import work.guigen.projects.xml.dtd.ContentElement;
import work.guigen.projects.xml.dtd.Element;
import work.guigen.projects.xml.serializer.util.PrettyPrintHelper;

import java.util.List;

public class ElementSerializer implements DefaultBeanSerializer {
    @Override
    public String serialize(Object bean) {
        checkClass(bean);
        Element value = (Element) bean;
        setChildElementDepth(value);
        boolean addNewLineAfterTag = addNewLineAfterTag(value);
        String indentString = new PrettyPrintHelper().getIndentString(value);
        StringBuilder builder = new StringBuilder();
        if (value.getSTag() != null) {
            String serializeCode = serializeField(value.getSTag());
            if (serializeCode != null) {
                preprocessSTag(bean, builder, indentString);
                builder.append(serializeCode);
                postprocessSTag(bean, builder, addNewLineAfterTag);
            }
        }
        if (value.getContent() != null) {
            String serializeCode = serializeField(value.getContent());
            if (serializeCode != null) {
                builder.append(serializeCode);
            }
        }
        if (value.getETag() != null) {
            String serializeCode = serializeField(value.getETag());
            if (serializeCode != null) {
                preprocessETag(bean, builder, indentString);
                builder.append(serializeCode);
                postprocessETag(bean, builder, addNewLineAfterTag);
            }
        }
        if (value.getEmptyElemTag() != null) {
            String serializeCode = serializeField(value.getEmptyElemTag());
            if (serializeCode != null) {
                preprocessEmptyElemTag(bean, builder, indentString);
                builder.append(serializeCode);
                postprocessEmptyElemTag(bean, builder, addNewLineAfterTag);
            }
        }
        return builder.toString();
    }

    /**
     * 设置子元素的深度，用于美化打印
     * 最高一层深度为0
     * 这里暂时还没有考虑value.getContentElements()其他的类型。
     */
    public void setChildElementDepth(Element value) {
        // 其实这里可以加SerializeProperties.prettyPrint略微提升一点性能
        for (ContentElement contentElement : value.getContentElements()) {
            if (contentElement.getValue() != null) {
                contentElement.getValue().setDepth(value.getDepth() + 1);
            }
        }
    }

    /**
     * 判断是否要在tag后加新的一行，用于美化打印
     */
    public boolean addNewLineAfterTag(Element value) {
        if (SerializeProperties.prettyPrint) {
            List<ContentElement> contentElements = value.getContentElements();
            // 只有当elements的size为1，并且其中的元素为CharData的时候，结果为false
            // 缺少null判断。contentElements.get(0).getValue()可能为null
            return !(contentElements.size() == 1
                    && SerializeProperties.noLineBreakBetweenTags
                    && contentElements.get(0).getValue() != null
                    && contentElements.get(0).getValue().getClass() != CharData.class);
        }
        return true;
    }

    @Override
    public List<Class<?>> getSupportedClasses() {
        return List.of(Element.class);
    }

    /**
     * 默认的处理方法
     */
    public void defaultPreprocessSTag(Object bean, StringBuilder builder, String indentString) {
        if (SerializeProperties.prettyPrint) {
            builder.append(indentString);
        }
    }

    /**
     * 默认的处理方法
     */
    public void defaultPostprocessSTag(Object bean, StringBuilder builder, boolean addNewLineAfterTag) {
        if (addNewLineAfterTag) {
            builder.append("\n");
        }
    }

    public void preprocessSTag(Object bean, StringBuilder builder, String indentString) {
        defaultPreprocessSTag(bean, builder, indentString);
    }

    public void postprocessSTag(Object bean, StringBuilder builder, boolean addNewLineAfterTag) {
        defaultPostprocessSTag(bean, builder, addNewLineAfterTag);
    }

    public void preprocessETag(Object bean, StringBuilder builder, String indentString) {
        defaultPreprocessSTag(bean, builder, indentString);
    }

    public void postprocessETag(Object bean, StringBuilder builder, boolean addNewLineAfterTag) {
        defaultPostprocessSTag(bean, builder, addNewLineAfterTag);
    }

    /**
     * 预处理builder
     */
    public void preprocessEmptyElemTag(Object bean, StringBuilder builder, String indentString) {
        defaultPreprocessSTag(bean, builder, indentString);
    }

    /**
     * 后处理builder
     */
    public void postprocessEmptyElemTag(Object bean, StringBuilder builder, boolean addNewLineAfterTag) {
        defaultPostprocessSTag(bean, builder, addNewLineAfterTag);
    }

}
