package guru.qa.countries.service;

import guru.qa.countries.domain.Country;
import guru.qa.countries.dto.CountryDto;

import java.util.List;

public interface CountryService {

    List<Country> allCountries();

    Country updateCountry(String code, CountryDto countryDto);

    Country addCountry(CountryDto countryDto);
}
