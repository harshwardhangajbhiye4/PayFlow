package com.payflow.merchant.dto.Response;

import com.payflow.common.enums.Environment;

import java.util.UUID;

public record ApiKeyCreateResponse (
        UUID id,
        String KeyId,
        String KeySecret,
        Environment environment
){
}
