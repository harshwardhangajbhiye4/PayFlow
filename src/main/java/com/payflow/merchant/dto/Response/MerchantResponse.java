package com.payflow.merchant.dto.Response;

import com.payflow.common.enums.BusinessType;
import com.payflow.common.enums.MerchantStatus;

import java.util.UUID;

public record MerchantResponse (
        UUID id,
        String name,
        String email,
        String businessName,
        BusinessType businessType,
        MerchantStatus merchantStatus
) {
}


