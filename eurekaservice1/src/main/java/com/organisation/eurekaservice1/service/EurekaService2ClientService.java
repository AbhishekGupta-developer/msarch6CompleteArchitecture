package com.organisation.eurekaservice1.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "eurekaservice2")
public interface EurekaService2ClientService {
    @GetMapping
    ResponseEntity<String> es2ServerStatus();

    @GetMapping("/api")
    ResponseEntity<String> es2ApiStatus();
}

