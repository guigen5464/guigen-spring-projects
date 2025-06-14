package work.guigen.projects.util.serializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.dataformat.xml.ser.ToXmlGenerator;
import work.guigen.projects.util.mapper.SqlAction;

import java.io.IOException;

public class SqlActionSerializer extends JsonSerializer<SqlAction> {
    @Override
    public void serialize(SqlAction value, JsonGenerator gen, SerializerProvider provider) throws IOException {
//        gen.writeRawValue(value.getValue()); // 直接写入未转义的内容
        // 1. 检查是否在 XML 模式下运行
        if (gen instanceof ToXmlGenerator) {
            ToXmlGenerator xmlGen = (ToXmlGenerator) gen;

            // 2. 手动写入 XML 开始标签（如 `<RawXmlContent>`）
            xmlGen.writeStartObject();

            // 3. 写入其他字段（id, resultMap），让 Jackson 自动处理 @JacksonXmlProperty
            xmlGen.setNextIsAttribute(true);
            xmlGen.writeFieldName("id");
            xmlGen.writeString(value.getId());

            xmlGen.setNextIsAttribute(true);
            xmlGen.writeFieldName("resultMap");
            xmlGen.writeString(value.getResultMap());

            // 4. 手动写入 `value` 字段（不转义）
            xmlGen.writeRaw("\n");
            xmlGen.writeRaw("\t");
            xmlGen.setNextIsAttribute(false);
            xmlGen.writeRaw(value.getContent());
            xmlGen.writeRaw("\n");

            // 5. 关闭 XML 标签
            xmlGen.writeEndObject();
        } else {
            // 非 XML 模式（JSON），按默认方式处理
            gen.writeStartObject();
            gen.writeStringField("id", value.getId());
            gen.writeStringField("resultMap", value.getResultMap());
            gen.writeRawValue("\"" + value.getContent() + "\"");
            gen.writeEndObject();
        }
    }


}