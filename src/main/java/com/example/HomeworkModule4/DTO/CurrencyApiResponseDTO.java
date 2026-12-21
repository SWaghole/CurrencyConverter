package com.example.HomeworkModule4.DTO;

import lombok.Data;

import java.util.Map;

@Data
public class CurrencyApiResponseDTO {
    private Map<String, Double> data;
}
