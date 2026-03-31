package com.schedulink.customer.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.schedulink.customer.dto.ApiResponse;


@FeignClient(name = "schedulink-consultant-service")
public interface ConsultantClient {
	@GetMapping("schedulink/api/consultant/service/get-slot-price/{slotId}")
	ApiResponse<Double> getSlotPrice(@PathVariable Long slotId);
}
