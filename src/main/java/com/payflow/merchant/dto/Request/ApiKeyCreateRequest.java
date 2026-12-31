package com.payflow.merchant.dto.Request;

import com.payflow.common.enums.Environment;

public record ApiKeyCreateRequest(
        Environment environment
) {
}
