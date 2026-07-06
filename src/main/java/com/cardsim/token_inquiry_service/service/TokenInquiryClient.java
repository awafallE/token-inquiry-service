package com.cardsim.token_inquiry_service.service;

import com.cardsim.token_inquiry_service.dto.TokenResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class TokenInquiryClient {
    private final RestClient restClient;
    public TokenInquiryClient(RestClient restClient) {
        this.restClient = restClient;
    }
    //forwards the client's Bearer token to card-service
    public TokenResponse getToken(String tokenValue,String bearerToken) {

        return restClient.get()
                .uri("/api/cards/tokens/{tokenValue}", tokenValue)
                .header("Authorization", bearerToken)
                .retrieve()
                .body(TokenResponse.class);
    }
}
