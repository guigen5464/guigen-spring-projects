package work.guigen.projects.dtd.mysql;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateDefinition {
    private String colName;
    private ColumnDefinition columnDefinition;

    public CreateDefinition(String colName) {
        this.colName = colName;
    }

    public CreateDefinition(String colName, ColumnDefinition columnDefinition) {
        this.colName = colName;
        this.columnDefinition = columnDefinition;
    }
}
