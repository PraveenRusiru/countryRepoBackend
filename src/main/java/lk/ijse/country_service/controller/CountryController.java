package lk.ijse.country_service.controller;

import lk.ijse.country_service.dto.CountryDTO;
import lk.ijse.country_service.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/country")
@RestController
@RequiredArgsConstructor
public class CountryController {
    private final CountryService countryService;
    @GetMapping("/fetch")
    public ResponseEntity<List<CountryDTO>> fetchCountries() {
        List<CountryDTO> countryDTOS = countryService.fetchCountries();
        if (countryDTOS.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(countryDTOS);
    }
    @PostMapping("/search")
    public ResponseEntity<List<CountryDTO>> searchCountries(@RequestBody String keyword) {
        List<CountryDTO> countryDTOS = countryService.searchCountries(keyword);
        if (countryDTOS.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(countryDTOS);
    }
}
