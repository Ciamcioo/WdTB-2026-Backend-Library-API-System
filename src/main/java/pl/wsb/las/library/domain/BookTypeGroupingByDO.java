package pl.wsb.las.library.domain;

import lombok.Getter;
import lombok.Setter;
import pl.wsb.las.library.entity.Type;

import java.util.StringJoiner;

@Getter
@Setter
public class BookTypeGroupingByDO {
    private Type type;
    private Long typeCount;
    private Double avgNumberOfPages ;

    public BookTypeGroupingByDO() {
       // required by JPA
    }

    public BookTypeGroupingByDO(Type type, Long typeCount, Double avgNumberOfPages) {
        this.type = type;
        this.typeCount = typeCount;
        this.avgNumberOfPages = avgNumberOfPages;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", BookTypeGroupingByDO.class.getSimpleName() + "[", "]")
                .add("type=" + type)
                .add("typeCount=" + typeCount)
                .add("avgNumberOfPages=" + avgNumberOfPages)
                .toString();
    }
}
