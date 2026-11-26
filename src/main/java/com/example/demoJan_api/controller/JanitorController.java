package com.example.demoJan_api.controller;

import com.example.demoJan_api.api.JanitorRequest;
import com.example.demoJan_api.api.JanitorResponse;
import com.example.demoJan_api.service.JanitorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/janitor")
@Tag(name = "Janitor", description = "Minimum trips calculation")
public class JanitorController {

    private final JanitorService service;

    public JanitorController(JanitorService service) {
        this.service = service;
    }

    @Operation(summary = "Calculate the minimum number of trips for the given bag weights")
    @PostMapping("/trips")
    public JanitorResponse trips(@Valid @RequestBody JanitorRequest request) {
        int trips = service.minTrips(request.weights());
        return new JanitorResponse(request.weights().size(), trips);
    }
    
   
}