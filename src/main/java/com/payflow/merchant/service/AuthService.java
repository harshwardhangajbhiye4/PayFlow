package com.payflow.merchant.service;

import com.payflow.merchant.dto.Request.MerchantSignUpRequest;
import com.payflow.merchant.dto.Response.MerchantResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;


public interface AuthService {
    MerchantResponse signUp( MerchantSignUpRequest request);
}
