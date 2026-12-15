package pl.wsb.las.library.application;

import pl.wsb.las.library.domain.AddBookDTO;
import pl.wsb.las.library.domain.BookDTO;

import java.util.List;

public interface BookServiceInterface {

    List<BookDTO> getBooksForAuthor(String lastName);

    void addNewBook(AddBookDTO newBook);
}
