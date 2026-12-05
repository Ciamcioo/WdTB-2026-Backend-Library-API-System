package pl.wsb.las.library.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.las.library.domain.BookTypeGroupingByDO;
import pl.wsb.las.library.entity.Author;
import pl.wsb.las.library.entity.Book;
import pl.wsb.las.library.entity.Type;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository repository;

    @Test
    @DisplayName("P1 Jakie książki napisał autor o podanym nazwisku? Od najnowszego roku wydania.")
    void shouldFetchBooksByAuthorLastNameSortedByTheYearOfPublishDesc() {
        String lastName = "Sapkowski";
        List<Book> sapkowskiBooks = List.of(
                new Book(9788375780635L, "Ostatnie życzenie", new Author("Andrzej", lastName), 332L, 1993, Type.FANTASY),
                new Book(9788375780642L, "Miecz przeznaczenia", new Author("Andrzej", lastName), 384L, 1992, Type.FANTASY)
        );
        List<Book> expectedBooks = repository.findBooksByAuthor_LastNameOrderByPublishYearDesc(lastName);

        assertBookDetails(sapkowskiBooks.get(0), expectedBooks.get(0));
        assertBookDetails(sapkowskiBooks.get(1), expectedBooks.get(1));
    }


    @Test
    @DisplayName("P3 Jak wygląda księgozbiór według gatunków? Wynik: gatunek, liczba książek, średnia liczba stron, od największej liczby książek.")
    void tmpName() {
        Type mostPopularType = Type.FANTASY;
        Type leastPopularType = Type.THRILLER;

       List<BookTypeGroupingByDO> expectedGroupBy = repository.groupByBookingType();
       expectedGroupBy.forEach(obj -> System.out.println(Objects.requireNonNull(obj).toString()));

       assertEquals(mostPopularType, expectedGroupBy.getFirst().getType());
       assertEquals(leastPopularType, expectedGroupBy.getLast().getType());
    }

    private void assertBookDetails(Book expectedBook, Book testedBook) {
        assertEquals(expectedBook.getIsbn(), testedBook.getIsbn());
        assertEquals(expectedBook.getTitle(), testedBook.getTitle());
        assertEquals(expectedBook.getAuthor().getFirstName(), testedBook.getAuthor().getFirstName());
        assertEquals(expectedBook.getAuthor().getLastName(), testedBook.getAuthor().getLastName());
        assertEquals(expectedBook.getPages(), testedBook.getPages());
        assertEquals(expectedBook.getPublishYear(), testedBook.getPublishYear());
    }
}