package be.ipeters.sdjpalikespringdatarest.services;

import be.ipeters.sdjpalikespringdatarest.domain.Beer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;
import java.util.UUID;

public interface BeerService {
    
    Page<Beer> listBeers(Pageable pageable);
    Optional<Beer> getBeerById(UUID id);
    Beer saveBeer(Beer beer);
    void deleteBeer(UUID id);
    Optional<Beer> getBeerByUpc(String upc);
    
    boolean existsById(UUID id);
}