package com.cardsim.token_inquiry_service.controller;


import com.cardsim.token_inquiry_service.dto.TokenResponse;
import com.cardsim.token_inquiry_service.service.TokenInquiryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tokens")
public class TokenInquiryController {
    private final TokenInquiryService tokenInquiryService;
    public TokenInquiryController(TokenInquiryService tokenInquiryService) {
        this.tokenInquiryService = tokenInquiryService;
    }
    @GetMapping("/{tokenValue}")
    public ResponseEntity<TokenResponse> getTokenValue(@PathVariable  String tokenValue,@RequestHeader("Authorization")String bearerToken) {
        TokenResponse token =  tokenInquiryService.getTokenByValue(tokenValue,bearerToken);
        return ResponseEntity.status(HttpStatus.OK).body(token);
    }


}

