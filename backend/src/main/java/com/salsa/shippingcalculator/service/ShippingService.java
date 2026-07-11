package com.salsa.shippingcalculator.service;

import com.salsa.shippingcalculator.dto.CalculateShippingRequest;
import com.salsa.shippingcalculator.dto.CalculateShippingResponse;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

	public CalculateShippingResponse calculate(CalculateShippingRequest request) {
		BigDecimal totalPrice = request.shippingType()
				.calculatePrice(request.distanceInKm(), request.weightInKg())
				.setScale(2, RoundingMode.HALF_UP);

		return new CalculateShippingResponse(request.shippingType(), totalPrice);
	}
}
