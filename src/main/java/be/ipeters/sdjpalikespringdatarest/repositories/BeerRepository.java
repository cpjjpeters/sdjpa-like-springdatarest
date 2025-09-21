package be.ipeters.sdjpalikespringdatarest.repositories;

import be.ipeters.sdjpalikespringdatarest.domain.Beer;
import be.ipeters.sdjpalikespringdatarest.domain.BeerStyle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface BeerRepository extends JpaRepository<Beer, UUID> {
        Page<Beer> findAllByBeerName(String beerName, Pageable pageable);

    Page<Beer> findAllByBeerStyle(BeerStyle beerStyle, Pageable pageable);

    Page<Beer> findAllByBeerNameAndBeerStyle(String beerName, BeerStyle beerStyle, Pageable pageable);

   // Beer findByUpc(String upc);
    Optional<Beer> findByUpc(String upc);
}
