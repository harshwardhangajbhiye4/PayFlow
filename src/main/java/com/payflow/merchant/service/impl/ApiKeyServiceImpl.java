package com.payflow.merchant.service.impl;

import com.payflow.common.exceptions.ResourceNotFoundException;
import com.payflow.merchant.dto.Request.ApiKeyCreateRequest;
import com.payflow.merchant.dto.Response.ApiKeyCreateResponse;
import com.payflow.merchant.entity.ApiKey;
import com.payflow.merchant.entity.Merchant;
import com.payflow.merchant.repository.ApiKeyRepository;
import com.payflow.merchant.repository.MerchantRepository;
import com.payflow.merchant.service.ApiKeyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApiKeyServiceImpl implements ApiKeyService {

    private final ApiKeyRepository apiKeyRepository;
    private final MerchantRepository merchantRepository;

    @Override
    public ApiKeyCreateResponse create(UUID merchantId, ApiKeyCreateRequest apiKeyCreateRequest) {

        Merchant merchant = merchantRepository.findById(merchantId).orElseThrow(() -> new ResourceNotFoundException("merchant", merchantId, "Merchant not found with id "+merchantId));

        String keyId = "payF"+apiKeyCreateRequest.environment().name().toUpperCase()+"big_secret_id";

        String rawSecret = "big_random_secret"; // TODO: REPLACE WITH CRYPTO

        ApiKey apiKey = ApiKey.builder()
                .merchant(merchant)
                .keyId(keyId)
                .keySecretHash(rawSecret)
                .environment(apiKeyCreateRequest.environment())
                .build();

        apiKeyRepository.save(apiKey);

        return new ApiKeyCreateResponse(apiKey.getId(), keyId, rawSecret, apiKey.getEnvironment());
    }
}
