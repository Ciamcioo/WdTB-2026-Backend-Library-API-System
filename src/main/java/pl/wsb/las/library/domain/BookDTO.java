package pl.wsb.las.library.domain;

import pl.wsb.las.library.entity.Type;

public record BookDTO(
       Long isbn,
       String title,
       Long pages,
       Integer publishYear,
       Type type
) {
}
