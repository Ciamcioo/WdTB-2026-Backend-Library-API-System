package pl.wsb.las.library.service;

import org.springframework.stereotype.Component;
import pl.wsb.las.library.domain.BookDTO;
import pl.wsb.las.library.entity.Book;

@Component
class BookMapperImpl implements BookMapper {

    @Override
    public BookDTO from(Book entity) {
        return null;
    }
}
