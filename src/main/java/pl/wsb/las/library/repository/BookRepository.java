package pl.wsb.las.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.las.library.domain.BookTypeGroupingByDO;
import pl.wsb.las.library.entity.Book;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findBooksByAuthor_LastNameOrderByPublishYearDesc(String authorLastName);

    @Query("SELECT new pl.wsb.las.library.domain.BookTypeGroupingByDO(b.type, COUNT(b.isbn), AVG(b.pages))" +
            "FROM Book b " +
            "GROUP BY b.type " +
            "ORDER BY COUNT(b.isbn) DESC")
    List<BookTypeGroupingByDO> groupByBookingType();

}