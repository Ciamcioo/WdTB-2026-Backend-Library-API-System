package pl.wsb.las.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.las.library.domain.BookTypeGrouping;
import pl.wsb.las.library.entity.Book;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findBooksByAuthor_LastNameOrderByPublishYearDesc(String authorLastName);

    @Query("SELECT b.type AS type, COUNT(b.isbn) AS typeCount, AVG(b.pages) AS avgNumberOfPages " +
            "FROM Book b " +
            "GROUP BY b.type " +
            "ORDER BY typeCount DESC")
    List<BookTypeGrouping> groupByBookingType();

}