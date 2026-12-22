package pl.wsb.las.library.application;

import io.micrometer.common.util.StringUtils;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pl.wsb.las.library.domain.AddBookDTO;
import pl.wsb.las.library.domain.BookDTO;
import pl.wsb.las.library.domain.BookTypeGrouping;
import pl.wsb.las.library.domain.BookTypeReportDTO;
import pl.wsb.las.library.entity.Author;
import pl.wsb.las.library.entity.Book;
import pl.wsb.las.library.repository.BookRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class BookService implements BookServiceInterface {

    private final AuthorServiceInterface authorService;
    private final BookRepository repository;
    private final BookMapper mapper;

    public BookService(AuthorServiceInterface authorService,
                       BookRepository repository,
                       BookMapper mapper) {
        this.authorService = authorService;
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<BookDTO> getBooksForAuthor(String lastName) {
        if (lastName == null || StringUtils.isBlank(lastName)) {
            throw new IllegalArgumentException("Last name should not be null or blank");
        }

        List<Book> authorBooks = repository.findBooksByAuthor_LastNameOrderByPublishYearDesc(lastName);

        return Optional.of(authorBooks)
                .orElse(Collections.emptyList())
                .stream()
                .map(mapper::mapEntityToBookDto)
                .toList();
    }

    @Override
    public BookDTO getBookByIsbn(Long isbn) {
        if (isbn == null) {
            throw new IllegalArgumentException("ISBN should not be null");
        }

        Optional<Book> bookOpt = repository.findById(isbn);

        if (bookOpt.isEmpty()) {
            throw new BookNotFound("Book with ISBN " + isbn + " does not exist.");
        }

        return mapper.mapEntityToBookDto(bookOpt.get());
    }

    @Override
    public List<BookTypeReportDTO> getBookTypeReport() {
        List<BookTypeGrouping> report = repository.groupByBookingType();

        return Optional.ofNullable(report)
                .orElse(Collections.emptyList())
                .stream()
                .map(mapper::mapGroupingToBookTypeReportDto)
                .toList();
    }

    @Override
    @Transactional
    public void addNewBook(AddBookDTO newBook) {
        Author author = authorService.getAuthorByFistNameAndLastName(newBook.firstName(), newBook.lastName());
        Book entity = mapper.mapAddBookDtoToEntity(newBook);
        entity.setAuthor(author);
        repository.save(entity);
    }
}
