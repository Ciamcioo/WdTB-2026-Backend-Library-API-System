package pl.wsb.las.account.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.las.account.entity.UserAccount;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
public class P2UserAccountRepositoryTest {

    @Autowired
    private UserAccountRepository repository;

    @Test
    @DisplayName("P2 Którzy czytelnicy mają co najmniej jedno wypożyczenie rozpoczęte w podanym okresie? Każdy czytelnik tylko raz.")
    void test() {
        int expectedSize = 2;
        LocalDate startDate = LocalDate.of(2026, 10, 25);
        LocalDate endDate = LocalDate.of(2026, 11, 6);

        List<UserAccount> result =
                repository.findAllUsersWithActiveRentsWithinDataRange(startDate, endDate);

        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(expectedSize, result.size());
    }
}
