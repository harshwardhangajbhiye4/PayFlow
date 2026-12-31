
package com.payflow.merchant.dto.Request;

import com.payflow.common.enums.BusinessType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MerchantSignUpRequest(

        @NotBlank(message = "Name cannot be blank")
        @Size(max = 50, message = "Name cannot exceed 50 characters")
        String name,

        @NotBlank(message = "Email cannot be blank")
        @Email(message = "Please provide a valid email")
        String email,

        @NotBlank(message = "Password cannot be blank")
        @Size(min = 8, message = "Password must be at least 8 characters long")
        String password,

        @NotBlank(message = "Business name cannot be blank")
        @Size(max = 100, message = "Business name cannot exceed 100 characters")
        String businessName,

        @NotNull(message = "Business type cannot be null")
        BusinessType businessType

) {}
