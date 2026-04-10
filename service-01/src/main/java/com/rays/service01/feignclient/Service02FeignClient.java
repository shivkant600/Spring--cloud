package com.rays.service01.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "service02")
public interface Service02FeignClient {

	@GetMapping("/User/display")
	public String display();
}
