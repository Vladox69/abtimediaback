package com.abitmedia.auth.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotNull @Email @NotBlank
        String email,
        @NotNull @Size(min = 8) @NotBlank
        String password,
        @NotNull
        String name
) {
}
