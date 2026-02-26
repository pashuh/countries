package guru.qa.countries.service;

import guru.qa.countries.domain.Country;
import guru.qa.countries.domain.CountryRequest;

import java.util.List;

public interface CountryService {

    List<Country> allCountries();

    Country updateCountry(CountryRequest countryDto);

    Country addCountry(CountryRequest countryDto);
}
