package com.cardsim.token_inquiry_service.service;

import com.cardsim.token_inquiry_service.dto.TokenResponse;
import org.springframework.stereotype.Service;

@Service
public class TokenInquiryService {
    private final TokenInquiryClient tokenInquiryClient;
    public TokenInquiryService(TokenInquiryClient tokenInquiryClient) {
        this.tokenInquiryClient = tokenInquiryClient;
    }
    public TokenResponse getTokenByValue(String tokenValue ,String bearerToken) {
        return tokenInquiryClient.getToken(tokenValue,bearerToken);
    }
}
