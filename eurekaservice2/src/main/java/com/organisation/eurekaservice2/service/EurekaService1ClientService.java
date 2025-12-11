package com.organisation.eurekaservice2.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "eurekaservice1")
public interface EurekaService1ClientService {
    @GetMapping
    ResponseEntity<String> es1ServerStatus();

    @GetMapping("/api")
    ResponseEntity<String> es1ApiStatus();
}
