package guru.qa.countries.domain;

import com.fasterxml.jackson.databind.JsonNode;
import guru.qa.countries.data.CountryEntity;

public record Country(String name, String code, JsonNode coordinates) {

    public static Country fromEntity(CountryEntity entity) {
        return new Country(
                entity.getName(),
                entity.getCode(),
                entity.getCoordinates()
        );
    }
}
