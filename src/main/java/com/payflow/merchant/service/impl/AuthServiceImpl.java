package com.payflow.merchant.service.impl;

import com.payflow.common.enums.MerchantStatus;
import com.payflow.common.enums.UserRole;
import com.payflow.common.exceptions.DuplicateResourceException;
import com.payflow.merchant.dto.Request.MerchantSignUpRequest;
import com.payflow.merchant.dto.Response.MerchantResponse;
import com.payflow.merchant.entity.AppUser;
import com.payflow.merchant.entity.Merchant;
import com.payflow.merchant.repository.AppUserRepository;
import com.payflow.merchant.repository.MerchantRepository;
import com.payflow.merchant.service.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@RequiredArgsConstructor
@Service
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final AppUserRepository appUserRepository;
    private final MerchantRepository merchantRepository;

    @Override
    @Transactional
    public MerchantResponse signUp(MerchantSignUpRequest request) {
        if (merchantRepository.existsByEmail(request.email())) {
            log.error("Merchant with email {} already exists", request.email());
            throw new DuplicateResourceException("DUPLICATE_MERCHANT_EMAIL", "Merchant with the email already exists");
        }

        Merchant merchant = Merchant.builder()
                .name(request.name())
                .email(request.email())
                .businessName(request.businessName())
                .businessType(request.businessType())
                .status(MerchantStatus.PENDING_KYC)
                .build();

        merchant = merchantRepository.save(merchant);

        AppUser appUser = AppUser.builder()
                .merchant(merchant)
                .email(request.email())
                .passwordHash(request.password()) // TODO - ENCRYPT THE PW
                .role(UserRole.OWNER)
                .build();

        appUserRepository.save(appUser);

        return new MerchantResponse(merchant.getId(), merchant.getName(), merchant.getEmail(), merchant.getBusinessName(), merchant.getBusinessType(), merchant.getStatus());
    }
}
