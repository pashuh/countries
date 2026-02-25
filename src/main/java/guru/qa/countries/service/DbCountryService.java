package guru.qa.countries.service;

import guru.qa.countries.data.CountryEntity;
import guru.qa.countries.data.CountryRepository;
import guru.qa.countries.domain.Country;
import guru.qa.countries.dto.CountryDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class DbCountryService implements CountryService{

    private final CountryRepository countryRepository;

    @Autowired
    public DbCountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    public List<Country> allCountries() {
        return countryRepository.findAll()
                .stream()
                .map(fe -> {
                    return new Country(
                            fe.getCode(),
                            fe.getName(),
                            fe.getCoordinates()
                    );
                }).toList();
   }

    @Override
    public Country updateCountry(String code, CountryDto countryDto) {
        CountryEntity entity = countryRepository.findByCode(code)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Страна с кодом: " + code + " не найдена"
                ));

        if(countryDto.name()!=null) {
            entity.setName(countryDto.name());
        }

        if(countryDto.coordinates()!=null) {
            entity.setCoordinates(countryDto.coordinates());
        }

        CountryEntity savedEntity = countryRepository.save(entity);
        return Country.fromEntity(savedEntity);
    }

    @Override
    public Country addCountry(CountryDto countryDto) {
        if(countryRepository.findByCode(countryDto.code()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Страна с кодом: " + countryDto.code() +
                    " уже существует"
            );
        }
        CountryEntity entity = new CountryEntity();
        entity.setName(countryDto.name());
        entity.setCode(countryDto.code());
        entity.setCoordinates(countryDto.coordinates());

        CountryEntity savedEntity = countryRepository.save(entity);
        return  Country.fromEntity(savedEntity);
    }
}
