package be.ipeters.sdjpalikespringdatarest.services;

import be.ipeters.sdjpalikespringdatarest.domain.Beer;
import be.ipeters.sdjpalikespringdatarest.repositories.BeerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BeerServiceImpl implements BeerService {
    
    private final BeerRepository beerRepository;
    
    @Override
    public Page<Beer> listBeers(Pageable pageable) {
        return beerRepository.findAll(pageable);
    }
    
    @Override
    public Optional<Beer> getBeerById(UUID id) {
        return beerRepository.findById(id);
    }
    
    @Override
    public Beer saveBeer(Beer beer) {
        return beerRepository.save(beer);
    }
    
    @Override
    public void deleteBeer(UUID id) {
        beerRepository.deleteById(id);
    }
    
    @Override
    public Optional<Beer> getBeerByUpc(String upc) {
        return beerRepository.findByUpc(upc);
    }
    
    @Override
    public boolean existsById(UUID id) {
        return beerRepository.existsById(id);
    }
}