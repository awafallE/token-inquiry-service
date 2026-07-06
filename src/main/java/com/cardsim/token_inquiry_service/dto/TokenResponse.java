package com.cardsim.token_inquiry_service.dto;


import com.cardsim.token_inquiry_service.model.TokenStatus;

public class TokenResponse {
    private String tokenValue;
    private String lastFourDigits;
    private TokenStatus status;

    public TokenResponse(String tokenValue, String lastFourDigits, TokenStatus status) {
        this.tokenValue = tokenValue;
        this.lastFourDigits = lastFourDigits;
        this.status = status;
    }

    public TokenResponse() {

    }

    public String getTokenValue() {
        return tokenValue;
    }

    public String getLastFourDigits() {
        return lastFourDigits;
    }

    public TokenStatus getStatus() {
        return status;
    }
}

