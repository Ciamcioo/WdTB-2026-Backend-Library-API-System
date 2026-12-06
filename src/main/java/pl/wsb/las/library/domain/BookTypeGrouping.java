package pl.wsb.las.library.domain;

import pl.wsb.las.library.entity.Type;

public interface BookTypeGrouping {
    Type getType();
    Long getTypeCount();
    Double getAvgNumberOfPages();
}
