package com.example.HomeworkModule4.controller;

import com.example.HomeworkModule4.DTO.CurrencyDTO;
import com.example.HomeworkModule4.client.ConverterClient;
import com.example.HomeworkModule4.services.CurrencyService;
import com.example.HomeworkModule4.services.CurrencyServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CurrencyController {

    private final CurrencyServiceImpl currencyService;

    @GetMapping("/convertCurrency")
    public ResponseEntity<CurrencyDTO> convertCurrency(
            @RequestParam String fromCurrency,
            @RequestParam String toCurrency,
            @RequestParam Double unit) {
        return ResponseEntity.ok(currencyService.getExchangeRate(fromCurrency, toCurrency, unit));
    }
}