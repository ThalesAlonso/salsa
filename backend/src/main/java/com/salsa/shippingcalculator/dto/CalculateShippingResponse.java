package com.salsa.shippingcalculator.dto;

import com.salsa.shippingcalculator.enums.ShippingType;
import java.math.BigDecimal;

public record CalculateShippingResponse(
		ShippingType shippingType,
		BigDecimal totalPrice
) {
}
