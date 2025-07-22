package work.guigen.projects.recognizer.mysql;

import org.apache.commons.lang3.StringUtils;
import work.guigen.projects.annotation.TableClass;
import work.guigen.projects.annotation.TableExclude;
import work.guigen.projects.annotation.TableInclude;
import work.guigen.projects.dtd.mysql.ColumnDefinition;
import work.guigen.projects.dtd.mysql.CreateDefinition;
import work.guigen.projects.dtd.mysql.CreateTable;
import work.guigen.recognizer.Recognizer;
import work.guigen.util.CaseUtils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 后续可能会添加其他的，比如创建数据等等，
 * 这个类有可能还会产生结构上的变动
 */
public class CreateTableSqlRecognizer implements Recognizer<CreateTable> {
    public CreateTable recognize(Class<?> clazz) {
        List<Field> fields = recognizeTableFields(clazz);
        // createDefinitions
        List<CreateDefinition> createDefinitions = new ArrayList<>();
        for (Field field : fields) {
            TableInclude tableInclude = field.getAnnotation(TableInclude.class);
            CreateDefinition createDefinition = constructCreateDefinition(field, tableInclude);
            createDefinitions.add(createDefinition);
        }
        // createTable
        CreateTable createTable = getCreateTable(clazz);
        createTable.setCreateDefinitions(createDefinitions);
        return createTable;
    }

    @Override
    public String getFilePath(Class<?> clazz, String module, String codeRoot) {
        return getFilePathToCreate(clazz, module, codeRoot,
                cl -> null,
                cl -> getCreateSqlFileShortName(cl) + ".sql");
    }

    public String getCreateSqlFileShortName(Class<?> clazz) {
        return CaseUtils.camelToSnake(clazz.getSimpleName());
    }

    /**
     * 识别出需要创建表格的字段
     */
    public List<Field> recognizeTableFields(Class<?> clazz) {
        List<Field> resultFields = new ArrayList<>();
        Field[] declaredFields = clazz.getDeclaredFields();
        List<Field> fieldsWithoutExclude = Arrays.stream(declaredFields)
                .filter(field -> !field.isAnnotationPresent(TableExclude.class))
                .toList();
        // 是否需要显示声明
        TableClass tableClass = clazz.getAnnotation(TableClass.class);
        boolean explicitlyIncluded = tableClass != null && tableClass.onlyExplicitlyIncluded();
        for (Field field : fieldsWithoutExclude) {
            if (!explicitlyIncluded || field.isAnnotationPresent(TableInclude.class)) {
                resultFields.add(field);
            }
        }
        return resultFields;
    }

    public CreateDefinition constructCreateDefinition(Field field, TableInclude tableInclude) {
        // 驼峰命名法转下划线命名法（也叫蛇形命名法）
        String column = CaseUtils.camelToSnake(field.getName());
        ColumnDefinition columnDefinition = getDefaultColumnDefinition(field);
        if (tableInclude != null) {
            columnDefinition.setAutoIncrement(tableInclude.autoIncrement());
            columnDefinition.setPrimaryKey(tableInclude.primaryKey());
            columnDefinition.setNotNull(tableInclude.notNull());
            if (StringUtils.isNotBlank(tableInclude.dataType())) {
                columnDefinition.setDataType(tableInclude.dataType());
            }
            if (StringUtils.isNotBlank(tableInclude.defaultValue())) {
                columnDefinition.setDefaultValue(tableInclude.defaultValue());
            }
        }
        return new CreateDefinition(column, columnDefinition);
    }

    /**
     * 类型默认转换的关系
     * <pre>
     * Long             bigint
     * Integer          bigint
     * String           varchar(255)
     * java.util.Date   timestamp
     * Boolean          tinyint
     * </pre>
     * <p>
     * 其他的类型以后有需要再加
     */
    public ColumnDefinition getDefaultColumnDefinition(Field field) {
        Class<?> fieldClazz = field.getType();
        ColumnDefinition columnDefinition = null;
        if (fieldClazz == Long.class) {
            columnDefinition = new ColumnDefinition("bigint");
        } else if (fieldClazz == Integer.class) {
            columnDefinition = new ColumnDefinition("bigint");
        } else if (fieldClazz == String.class) {
            columnDefinition = new ColumnDefinition("varchar(255)");
        } else if (fieldClazz == Date.class) {
            columnDefinition = new ColumnDefinition("timestamp");
        } else if (fieldClazz == Boolean.class) {
            columnDefinition = new ColumnDefinition("tinyint");
        } else {
            // 默认情况下暂时不操作。如果有公共的可以加上。用户如果有自定义的就自己设置类型
            columnDefinition = new ColumnDefinition();
        }
        return columnDefinition;
    }

    public String getTableName(Class<?> clazz) {
        TableClass tableClass = clazz.getAnnotation(TableClass.class);
        if (tableClass != null && tableClass.tableName() != null) {
            return tableClass.tableName();
        }
        // 如果为空，则默认使用蛇形命名法生成表明
        return CaseUtils.camelToSnake(clazz.getSimpleName());
    }

    /**
     * 获取默认的创建表格。
     * <p>
     * 设置了 表名 和 ifNotExists
     */
    public CreateTable getCreateTable(Class<?> clazz) {
        CreateTable createTable = new CreateTable();
        createTable.setTblName(getTableName(clazz));
        // 注解为空，或者默认情况下都为true，除非手动指定为false
        TableClass tableClass = clazz.getAnnotation(TableClass.class);
        boolean ifNotExists = tableClass == null || tableClass.ifNotExists();
        createTable.setIfNotExists(ifNotExists);
        return createTable;
    }

}
