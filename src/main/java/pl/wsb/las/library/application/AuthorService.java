package pl.wsb.las.library.application;

import org.springframework.stereotype.Service;
import pl.wsb.las.library.entity.Author;
import pl.wsb.las.library.repository.AuthorRepository;

import java.util.Optional;

@Service
public class AuthorService implements AuthorServiceInterface {

    private final AuthorRepository repository;

    public AuthorService(AuthorRepository repository) {
        this.repository = repository;
    }

    @Override
    public Author getAuthorByFistNameAndLastName(String firstName, String lastName) {
        Optional<Author> authorOpt = repository.findAuthorByFirstNameAndLastName(firstName, lastName);

        if (authorOpt.isEmpty()) {
            throw new AuthorNotFound("Author with provided first and last name do not exists.");
        }

        return authorOpt.get();
    }
}
