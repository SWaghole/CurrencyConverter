package com.example.HomeworkModule4.services;

import com.example.HomeworkModule4.DTO.CurrencyDTO;
import com.example.HomeworkModule4.client.ConverterClientImpl;
import com.example.HomeworkModule4.entity.CurrencyEntity;
import com.example.HomeworkModule4.repository.CurrencyRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CurrencyServiceImpl implements CurrencyService {

    @Autowired
    private final CurrencyRepository currencyRepository;

    @Autowired
    private final ConverterClientImpl converterClient;

    public CurrencyDTO getExchangeRate(String currencyFrom, String currencyTo, Double unit) {
        String from = currencyFrom.toUpperCase();
        String to = currencyTo.toUpperCase();

        Double rate = converterClient.getConversion(from, to);
        Double convertedAmount = rate * unit;

        CurrencyEntity entity = CurrencyEntity
                .builder()
                .currencyFrom(from)
                .currencyTo(to)
                .build();

        currencyRepository.save(entity);

        return CurrencyDTO.builder()
                .currencyFrom(from)
                .currencyTo(to)
                .units(unit)
                .convertedAmount(convertedAmount)
                .build();

    }
}
