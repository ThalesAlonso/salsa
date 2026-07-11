package com.salsa.shippingcalculator.dto;

import com.salsa.shippingcalculator.enums.ShippingType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record CalculateShippingRequest(
		@NotNull(message = "Distance is required")
		@DecimalMin(value = "0.0", inclusive = false, message = "Distance must be greater than zero")
		BigDecimal distanceInKm,

		@NotNull(message = "Weight is required")
		@DecimalMin(value = "0.0", inclusive = false, message = "Weight must be greater than zero")
		BigDecimal weightInKg,

		@NotNull(message = "Shipping type is required")
		ShippingType shippingType
) {
}
