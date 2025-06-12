package work.guigen.projects.configuration;

import lombok.Data;

@Data
public class MapperProperties {
    /**
     * 美化打印的格式。
     * <pre>
     * 比如
     * &lt;select id="find" resultMap="work.guigen.User"&gt;select *
     * from user&lt;/select&gt;
     *
     * 转换后打印结果为
     *
     * &lt;select id="find" resultMap="work.guigen.User"&gt;
     *     select *
     *     from user
     * &lt;/select&gt;
     *
     * </pre>
     */
    private Boolean prettySqlFormat = true;

//    尝试后发现通过转义字符的方式实现不了尖括号转义，也不利于序列化和反序列化，所以下面的方案不再继续实施。
//    /**
//     * 请使用Intellij IDEA自带的查看注释的工具查看，防止因为转义字符问题产生歧义
//     * 方法。光标选中escapePureMapperSql字段后, 使用快捷键 Ctrl + Q 即可查看注释
//     *
//     * <pre>
//     * 对Mapper.xml格式的sql语句进行转义。
//     * 因为使用的xstream在生成mapper文件的时候会对比如&lt;where&gt;之类的进行转义。
//     * 导致生成的文件有问题，所以为了可以让用户直接复制原来的包含尖括号的代码，不用进行转义这一步操作，
//     * 所以会对sql语句中的尖括号进行转义。
//     *
//     * 比如
//     *      select *
//     *      from example_abc
//     *      &lt;where&gt;
//     *          id = #{id}
//     *      &lt;/where&gt;
//     *
//     * 转义后为
//     *
//     *      select *
//     *      from example_abc
//     *      &lt;where&gt;
//     *          id = #{id}
//     *      &lt;/where&gt;
//     *
//     * </pre>
//     *
//     * 后续实际有可能会将对尖括号转义，替换为为使用MapperSql实体类的格式
//     */
//    private Boolean escapePureMapperSql = true;

}
