package com.salsa.shippingcalculator.controller;

import com.salsa.shippingcalculator.dto.CalculateShippingRequest;
import com.salsa.shippingcalculator.dto.CalculateShippingResponse;
import com.salsa.shippingcalculator.service.ShippingService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/shipping")
@CrossOrigin(origins = "http://localhost:4200")
public class ShippingController {

	private final ShippingService shippingService;

	public ShippingController(ShippingService shippingService) {
		this.shippingService = shippingService;
	}

	@PostMapping("/calculate")
	@Operation(summary = "Calculate shipping price")
	ResponseEntity<CalculateShippingResponse> calculate(@Valid @RequestBody CalculateShippingRequest request) {
		return ResponseEntity.ok(shippingService.calculate(request));
	}
}
