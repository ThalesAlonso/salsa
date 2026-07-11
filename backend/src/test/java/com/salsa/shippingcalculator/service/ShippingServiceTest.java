package com.salsa.shippingcalculator.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.salsa.shippingcalculator.dto.CalculateShippingRequest;
import com.salsa.shippingcalculator.dto.CalculateShippingResponse;
import com.salsa.shippingcalculator.enums.ShippingType;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ShippingServiceTest {

	private final ShippingService shippingService = new ShippingService();

	@Test
	void shouldCalculateStandardShipping() {
		CalculateShippingResponse response = shippingService.calculate(new CalculateShippingRequest(
				new BigDecimal("100"),
				new BigDecimal("8"),
				ShippingType.STANDARD
		));

		assertThat(response.shippingType()).isEqualTo(ShippingType.STANDARD);
		assertThat(response.totalPrice()).isEqualByComparingTo("176.00");
	}

	@Test
	void shouldCalculateExpressShipping() {
		CalculateShippingResponse response = shippingService.calculate(new CalculateShippingRequest(
				new BigDecimal("100"),
				new BigDecimal("8"),
				ShippingType.EXPRESS
		));

		assertThat(response.shippingType()).isEqualTo(ShippingType.EXPRESS);
		assertThat(response.totalPrice()).isEqualByComparingTo("298.00");
	}

	@Test
	void shouldCalculateOvernightShipping() {
		CalculateShippingResponse response = shippingService.calculate(new CalculateShippingRequest(
				new BigDecimal("100"),
				new BigDecimal("8"),
				ShippingType.OVERNIGHT
		));

		assertThat(response.shippingType()).isEqualTo(ShippingType.OVERNIGHT);
		assertThat(response.totalPrice()).isEqualByComparingTo("475.00");
	}
}
