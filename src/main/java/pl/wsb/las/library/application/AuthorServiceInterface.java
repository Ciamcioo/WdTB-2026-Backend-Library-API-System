package pl.wsb.las.library.application;

import pl.wsb.las.library.entity.Author;

public interface AuthorServiceInterface {

    Author getAuthorByFistNameAndLastName(String firstName, String lastName) throws AuthorNotFound;
}
