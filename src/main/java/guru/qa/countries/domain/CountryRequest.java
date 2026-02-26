package guru.qa.countries.domain;

import com.fasterxml.jackson.databind.JsonNode;

public record CountryRequest(
        String name,
        String code,
        JsonNode coordinates
) {
}
