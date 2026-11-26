package com.example.demoJan_api.api;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.List;

public record JanitorRequest(
        @NotEmpty
        @Size(max = 10000)
        List<@NotNull
             @DecimalMin("1.01")
             @DecimalMax("3.00")
             @Digits(integer = 1, fraction = 2) BigDecimal> weights) {
}