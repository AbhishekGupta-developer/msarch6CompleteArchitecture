package com.organisation.eurekaservice1.controller;

import com.organisation.eurekaservice1.service.EurekaService2ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/client/eurekaservice2")
public class EurekaService2ClientController {

    @Autowired
    private EurekaService2ClientService eurekaService2ClientService;

    @GetMapping
    ResponseEntity<String> es2ServerStatus() {
        return eurekaService2ClientService.es2ServerStatus();
    }

    @GetMapping("/api")
    ResponseEntity<String> es2ApiStatus() {
        return eurekaService2ClientService.es2ApiStatus();
    }
}
