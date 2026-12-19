package pl.wsb.las.library.application;

import pl.wsb.las.library.domain.AddBookDTO;
import pl.wsb.las.library.domain.BookDTO;
import pl.wsb.las.library.domain.BookTypeReportDTO;

import java.util.List;

public interface BookServiceInterface {

    List<BookDTO> getBooksForAuthor(String lastName);

    BookDTO getBookByIsbn(Long isbn);

    List<BookTypeReportDTO> getBookTypeReport();

    void addNewBook(AddBookDTO newBook);
}
