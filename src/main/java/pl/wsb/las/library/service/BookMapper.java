package pl.wsb.las.library.service;


import pl.wsb.las.library.domain.BookDTO;
import pl.wsb.las.library.entity.Book;

public interface BookMapper {

    BookDTO from(Book entity);
}
