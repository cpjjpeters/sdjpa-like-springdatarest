package be.ipeters.sdjpalikespringdatarest.controllers;

import be.ipeters.sdjpalikespringdatarest.domain.Beer;
import be.ipeters.sdjpalikespringdatarest.services.BeerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@Slf4j
@RequestMapping("/api/v1/beers")
@RequiredArgsConstructor
public class BeerController {
    
    private final BeerService beerService;


    @GetMapping
    public ResponseEntity<Page<Beer>> listBeers(
            @RequestParam(value = "pageNumber", required = false) Integer pageNumber,
            @RequestParam(value = "pageSize", required = false) Integer pageSize) {

        log.debug("Listing beers");

        if (pageNumber == null || pageNumber < 0) {
            pageNumber = 0;
        }

        if (pageSize == null || pageSize < 1) {
            pageSize = 25;
        }

        Page<Beer> beerPage = beerService.listBeers(PageRequest.of(pageNumber, pageSize));

        return new ResponseEntity<>(beerPage, HttpStatus.OK);
    }

    @GetMapping("/{beerId}")
    public ResponseEntity<Beer> getBeerById(@PathVariable("beerId") UUID beerId) {
        log.debug("Getting beer by ID: {}", beerId);

        return beerService.getBeerById(beerId)
                .map(beer -> new ResponseEntity<>(beer, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/upc/{upc}")
    public ResponseEntity<Beer> getBeerByUpc(@PathVariable("upc") String upc) {
        log.debug("Getting beer by UPC: {}", upc);

        return beerService.getBeerByUpc(upc)
                .map(beer -> new ResponseEntity<>(beer, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Beer> saveBeer(@RequestBody Beer beer) {
        log.debug("Saving new beer");

        Beer savedBeer = beerService.saveBeer(beer);

        return new ResponseEntity<>(savedBeer, HttpStatus.CREATED);
    }

    @PutMapping("/{beerId}")
    public ResponseEntity<Beer> updateBeer(@PathVariable("beerId") UUID beerId, @RequestBody Beer beer) {
        log.debug("Updating beer with ID: {}", beerId);

        Optional<Beer> existingBeer = beerService.getBeerById(beerId);

        if (existingBeer.isPresent()) {
            beer.setId(beerId);
            Beer updatedBeer = beerService.saveBeer(beer);
            return new ResponseEntity<>(updatedBeer, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{beerId}")
    public ResponseEntity<Void> deleteBeer(@PathVariable("beerId") UUID beerId) {
        log.debug("Deleting beer with ID: {}", beerId);

        Optional<Beer> beer = beerService.getBeerById(beerId);

        if (beer.isPresent()) {
            beerService.deleteBeer(beerId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
//
//    @GetMapping
//    public ResponseEntity<Page<Beer>> listBeers(Pageable pageable) {
//        Page<Beer> beers = beerService.listBeers(pageable);
//        return ResponseEntity.ok(beers);
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Beer> getBeerById(@PathVariable UUID id) {
//        return beerService.getBeerById(id)
//                .map(beer -> ResponseEntity.ok(beer))
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @GetMapping("/upc/{upc}")
//    public ResponseEntity<Beer> getBeerByUpc(@PathVariable String upc) {
//        return beerService.getBeerByUpc(upc)
//                .map(beer -> ResponseEntity.ok(beer))
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @PostMapping
//    public ResponseEntity<Beer> createBeer(@RequestBody Beer beer) {
//        Beer savedBeer = beerService.saveBeer(beer);
//        return ResponseEntity.status(HttpStatus.CREATED).body(savedBeer);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Beer> updateBeer(@PathVariable UUID id, @RequestBody Beer beer) {
//        if (!beerService.existsById(id)) {
//            return ResponseEntity.notFound().build();
//        }
//
//        beer.setId(id); // Ensure the ID is set correctly
//        Beer updatedBeer = beerService.saveBeer(beer);
//        return ResponseEntity.ok(updatedBeer);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteBeer(@PathVariable UUID id) {
//        if (!beerService.existsById(id)) {
//            return ResponseEntity.notFound().build();
//        }
//
//        beerService.deleteBeer(id);
//        return ResponseEntity.noContent().build();
//    }
}