package com.example.HomeworkModule4.services;

import com.example.HomeworkModule4.DTO.CurrencyDTO;

public interface CurrencyService {
    CurrencyDTO getExchangeRate(String currencyFrom, String currencyTo, Double unit);
}
