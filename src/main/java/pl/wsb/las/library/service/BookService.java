package pl.wsb.las.library.service;

import org.springframework.stereotype.Service;
import pl.wsb.las.library.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(final BookRepository repository) {
       this.repository = repository;
    }
}
