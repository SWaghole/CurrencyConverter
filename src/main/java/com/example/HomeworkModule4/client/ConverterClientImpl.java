package com.example.HomeworkModule4.client;

import com.example.HomeworkModule4.DTO.CurrencyApiResponseDTO;
import com.example.HomeworkModule4.DTO.CurrencyDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class ConverterClientImpl implements ConverterClient {

    @Autowired
    private final RestClient restClient;

    @Value("${currency_converter.api.key}")
    private String apiKey;

    public Double getConversion(String from, String to) {
        try {
            CurrencyApiResponseDTO conversion = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/latest")
                            .queryParam("apikey", apiKey)
                            .queryParam("base_currency", from)
                            .queryParam("convertedCurrencies", to)
                            .build())
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        throw new RuntimeException("Invalid API key or currency parameters");
                    }).body(new ParameterizedTypeReference<>() {
                    });
                return conversion.getData().get(to);
        } catch (Exception e) {
            throw new RuntimeException("Invalid API key or currency parameters");
        }
    }
}
