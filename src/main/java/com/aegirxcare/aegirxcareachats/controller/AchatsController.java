package com.aegirxcare.aegirxcareachats.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/achats")
public class AchatsController {

    public record AchatsStatusResponse(String service, String status) {}

    public record AchatsHealthResponse(String status, String service) {}

    @GetMapping({"", "/"})
    public AchatsStatusResponse getStatus() {
        return new AchatsStatusResponse("achats", "ready");
    }

    @GetMapping("/health")
    public AchatsHealthResponse getHealth() {
        return new AchatsHealthResponse("UP", "achats");
    }
}