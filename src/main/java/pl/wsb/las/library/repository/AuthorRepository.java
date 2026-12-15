package pl.wsb.las.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.las.library.entity.Author;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    @Query("SELECT a " +
           "FROM Author a " +
           "WHERE a.birthDate BETWEEN :startDate AND :endDate " +
           "AND a.deathDate IS NULL")
    List<Author> findAllAuthorsBornBetweenTimeRangeAndStillAlive(
            LocalDate startDate, LocalDate endDate);

    Optional<Author> findAuthorByFirstNameAndLastName(String firstName, String lastName);
}
