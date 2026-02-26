package guru.qa.countries.service;

import guru.qa.countries.data.CountryEntity;
import guru.qa.countries.data.CountryRepository;
import guru.qa.countries.domain.Country;
import guru.qa.countries.domain.CountryRequest;
import guru.qa.countries.exception.CountryAlreadyExistsException;
import guru.qa.countries.exception.CountryNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional
public class DbCountryService implements CountryService{

    private final CountryRepository countryRepository;

    @Autowired
    public DbCountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Country> allCountries() {
        return countryRepository.findAll()
                .stream()
                .map(fe -> {
                    return new Country(
                            fe.getName(),
                            fe.getCode(),
                            fe.getCoordinates()
                    );
                }).toList();
   }

    @Override
    public Country updateCountry(CountryRequest countryRequest) {
        CountryEntity entity = countryRepository.findByCode(countryRequest.code())
                .orElseThrow(() -> new CountryNotFoundException(countryRequest.code()));

        if(countryRequest.name()!=null) {
            entity.setName(countryRequest.name());
        }

        if(countryRequest.coordinates()!=null) {
            entity.setCoordinates(countryRequest.coordinates());
        }

        CountryEntity savedEntity = countryRepository.save(entity);
        return Country.fromEntity(savedEntity);
    }

    @Override
    public Country addCountry(CountryRequest countryRequest) {
        if(countryRepository.findByCode(countryRequest.code()).isPresent()) {
            throw new CountryAlreadyExistsException(countryRequest.code());
        }
        CountryEntity entity = new CountryEntity();
        entity.setName(countryRequest.name());
        entity.setCode(countryRequest.code());
        entity.setCoordinates(countryRequest.coordinates());

        CountryEntity savedEntity = countryRepository.save(entity);
        return  Country.fromEntity(savedEntity);
    }
}
