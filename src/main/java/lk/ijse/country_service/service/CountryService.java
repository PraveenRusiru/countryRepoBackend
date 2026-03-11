package lk.ijse.country_service.service;

import lk.ijse.country_service.dto.CountryDTO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class CountryService {
    private static final String API_URL =
            "https://restcountries.com/v3.1/all?fields=name,capital,region,population,flag";

    @Cacheable("countries")
    public List<CountryDTO> fetchCountries() {
        RestTemplate restTemplate = new RestTemplate();

        JsonNode response = restTemplate.getForObject(API_URL, JsonNode.class);

        List<CountryDTO> countries = new ArrayList<>();

        if (response != null && response.isArray()) {
            for (JsonNode item : response) {

                String name = item.path("name").path("common").asText("N/A");

                String capital = "N/A";
                JsonNode capitalNode = item.path("capital");
                if (capitalNode.isArray() && capitalNode.size() > 0) {
                    capital = capitalNode.get(0).asText("N/A");
                }

                String region = item.path("region").asText("N/A");
                long population = item.path("population").asLong(0);

                String flag = item.path("flag").path("png").asText("");

                countries.add(new CountryDTO(name, capital, region, population, flag));
            }
        }

        return countries;
    }

    public List<CountryDTO> searchCountries(String keyword) {
        return fetchCountries().stream()
                .filter(c -> c.getName().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

}
