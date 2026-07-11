package com.salsa.shippingcalculator.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ShippingControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void shouldCalculateShipping() throws Exception {
		mockMvc.perform(post("/shipping/calculate")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "distanceInKm": 100,
								  "weightInKg": 8,
								  "shippingType": "EXPRESS"
								}
								"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.shippingType").value("EXPRESS"))
				.andExpect(jsonPath("$.totalPrice").value(298.00));
	}

	@Test
	void shouldRejectInvalidDistance() throws Exception {
		mockMvc.perform(post("/shipping/calculate")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "distanceInKm": 0,
								  "weightInKg": 8,
								  "shippingType": "EXPRESS"
								}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.title").value("Invalid request"));
	}

	@Test
	void shouldRejectInvalidWeight() throws Exception {
		mockMvc.perform(post("/shipping/calculate")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "distanceInKm": 100,
								  "weightInKg": -1,
								  "shippingType": "EXPRESS"
								}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.title").value("Invalid request"));
	}

	@Test
	void shouldRejectMissingShippingType() throws Exception {
		mockMvc.perform(post("/shipping/calculate")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "distanceInKm": 100,
								  "weightInKg": 8
								}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.title").value("Invalid request"));
	}
}
