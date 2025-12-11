package com.organisation.eurekaservice2.controller;

import com.organisation.eurekaservice2.service.EurekaService1ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/client/eurekaservice1")
public class EurekaService1ClientController {

    @Autowired
    private EurekaService1ClientService eurekaService1ClientService;

    @GetMapping
    ResponseEntity<String> es1ServerStatus() {
        return eurekaService1ClientService.es1ServerStatus();
    }

    @GetMapping("/api")
    ResponseEntity<String> es1ApiStatus() {
        return eurekaService1ClientService.es1ApiStatus();
    }
}
