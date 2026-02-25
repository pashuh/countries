package guru.qa.countries.controller;

import guru.qa.countries.domain.Country;
import guru.qa.countries.dto.CountryDto;
import guru.qa.countries.service.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/country")
public class CountryController {

    private final CountryService countryService;

    @Autowired
    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/all")
    public List<Country> all() {
        return countryService.allCountries();
    }

    @PatchMapping("/{code}")
    public Country updateCountry(
            @PathVariable String code,
            @RequestBody CountryDto country
    ) {
        return countryService.updateCountry(code, country);
    }

    @PostMapping("/create")
    public Country addCountry(@RequestBody CountryDto countryDto) {
        return countryService.addCountry(countryDto);
    }
}
