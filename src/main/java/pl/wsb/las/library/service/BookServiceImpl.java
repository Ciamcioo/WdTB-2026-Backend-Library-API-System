package pl.wsb.las.library.service;

import io.micrometer.common.util.StringUtils;
import org.springframework.stereotype.Service;
import pl.wsb.las.library.domain.BookDTO;
import pl.wsb.las.library.entity.Book;
import pl.wsb.las.library.repository.BookRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository repository;
    private final BookMapper mapper;

    public BookServiceImpl(final BookRepository repository, final BookMapper mapper) {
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
                .map(mapper::from)
                .toList();
    }
}
