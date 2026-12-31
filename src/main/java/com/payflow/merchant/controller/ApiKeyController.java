package com.payflow.merchant.controller;
import com.payflow.merchant.dto.Request.ApiKeyCreateRequest;
import com.payflow.merchant.dto.Response.ApiKeyCreateResponse;
import com.payflow.merchant.service.ApiKeyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/merchant")
public class ApiKeyController {

    private final ApiKeyService apiKeyService;

    @PostMapping("/{merchantId}/apiKey")
    public ResponseEntity<ApiKeyCreateResponse> createApiKey(@PathVariable UUID merchantId, @RequestBody @Valid ApiKeyCreateRequest apiKeyCreateRequest){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(apiKeyService.create(merchantId, apiKeyCreateRequest));
    }
}
