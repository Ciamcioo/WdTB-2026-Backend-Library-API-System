package pl.wsb.las.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.las.account.entity.Location;

import java.util.List;

public interface LocationRepository extends JpaRepository<Location, Long> {
    List<Location> findAllByAddress_PostalCode(String addressPostalCode);
}
