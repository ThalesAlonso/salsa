package com.salsa.shippingcalculator.enums;

import java.math.BigDecimal;

public enum ShippingType {
	STANDARD("10", "1.5", "2"),
	EXPRESS("20", "2.5", "3.5"),
	OVERNIGHT("35", "4", "5");

	private final BigDecimal basePrice;
	private final BigDecimal distanceRate;
	private final BigDecimal weightRate;

	ShippingType(String basePrice, String distanceRate, String weightRate) {
		this.basePrice = new BigDecimal(basePrice);
		this.distanceRate = new BigDecimal(distanceRate);
		this.weightRate = new BigDecimal(weightRate);
	}

	public BigDecimal calculatePrice(BigDecimal distanceInKm, BigDecimal weightInKg) {
		return basePrice
				.add(distanceRate.multiply(distanceInKm))
				.add(weightRate.multiply(weightInKg));
	}
}
