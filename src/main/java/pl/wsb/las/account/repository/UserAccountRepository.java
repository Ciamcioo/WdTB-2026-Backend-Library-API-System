package pl.wsb.las.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.las.account.entity.UserAccount;

import java.time.LocalDate;
import java.util.List;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

    @Query("SELECT DISTINCT u " +
           "FROM UserAccount u " +
           "JOIN u.rents r " +
           "WHERE r.isReturned = false " +
           "AND r.dateRange.startDate <= :startDate " +
           "AND r.dateRange.endDate >= :endDate")
    List<UserAccount> findAllUsersWithActiveRentsWithinDataRange(
            LocalDate startDate, LocalDate endDate);
}
