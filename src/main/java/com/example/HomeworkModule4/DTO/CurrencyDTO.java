package com.example.HomeworkModule4.DTO;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CurrencyDTO {
    private String currencyFrom;
    private String currencyTo;
    private Double units;
    private Double convertedAmount;
}

