package pl.wsb.las.library.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.las.library.domain.BookTypeGrouping;
import pl.wsb.las.library.entity.Type;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class P3BookRepositoryTest {

    @Autowired
    private BookRepository repository;

    @Test
    @DisplayName("P3 Jak wygląda księgozbiór według gatunków? Wynik: gatunek, liczba książek, średnia liczba stron, od największej liczby książek.")
    void tmpName() {
        Type mostPopularType = Type.FANTASY;
        Type leastPopularType = Type.THRILLER;

       List<BookTypeGrouping> expectedGroupBy = repository.groupByBookingType();

       assertEquals(mostPopularType, expectedGroupBy.getFirst().getType());
       assertEquals(leastPopularType, expectedGroupBy.getLast().getType());
    }
}