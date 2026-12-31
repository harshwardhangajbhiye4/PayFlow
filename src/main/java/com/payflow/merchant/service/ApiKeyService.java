package com.payflow.merchant.service;

import com.payflow.merchant.dto.Request.ApiKeyCreateRequest;
import com.payflow.merchant.dto.Response.ApiKeyCreateResponse;
import jakarta.validation.Valid;

import java.util.UUID;

public interface ApiKeyService {
    ApiKeyCreateResponse create(UUID merchantId, @Valid ApiKeyCreateRequest apiKeyCreateRequest);
}
