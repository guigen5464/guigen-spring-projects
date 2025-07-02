package work.guigen.projects.util;

import org.junit.jupiter.api.Test;

import java.util.List;

public class StringUtilsTest {
    @Test
    public void testRepeat() {
        System.out.println(StringUtils.repeat("null", 5, ", "));
        System.out.println(String.join(", ", List.of(
                "String var1",
                "String var2"
        )));
    }


}
