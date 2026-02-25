package guru.qa.countries.dto;

import com.fasterxml.jackson.databind.JsonNode;

public record CountryDto(
        String name,
        String code,
        JsonNode coordinates) {
}
