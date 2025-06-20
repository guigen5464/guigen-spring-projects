package work.guigen.projects.xml.serializer;

public interface SerializeProperties {

    Boolean prettyPrint = true;
    String indentString = "\t";
    /**
     * 在两个tag之间如果只有字符串的话不换行。多用于比如pom文件中的属性
     * 在mybatis中为false
     */
    Boolean noLineBreakBetweenTags = false;

}
