package pl.wsb.las.library.service;

import pl.wsb.las.library.domain.BookDTO;

import java.util.List;

public interface BookService {

    List<BookDTO> getBooksForAuthor(String lastName);
}
