package guru.qa.countries.controller;

import guru.qa.countries.domain.Country;
import guru.qa.countries.domain.CountryRequest;
import guru.qa.countries.service.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/countries")
public class CountryController {

    private final CountryService countryService;

    @Autowired
    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping
    public List<Country> all() {
        return countryService.allCountries();
    }

    @PatchMapping("/{code}")
    public Country updateCountry(
            @RequestBody CountryRequest country
    ) {
        return countryService.updateCountry(country);
    }

    @PostMapping
    public Country addCountry(@RequestBody CountryRequest country) {
        return countryService.addCountry(country);
    }
}
