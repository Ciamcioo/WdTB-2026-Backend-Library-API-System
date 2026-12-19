package pl.wsb.las.library.domain;

import pl.wsb.las.library.entity.Type;

public record BookTypeReportDTO(
        Type type,
        Long typeCount,
        Double avgNumberOfPages
) {
}
