package com.example.hotelbooking.controller;

import com.example.hotelbooking.dto.PackagePlan;
import com.example.hotelbooking.dto.PricingRequest;
import com.example.hotelbooking.dto.PricingResponse;
import com.example.hotelbooking.service.PackageService;
import com.example.hotelbooking.service.PricingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pricing")
@CrossOrigin(origins = "*")
public class PricingController {

    private final PricingService pricingService;
    private final PackageService packageService;

    @Autowired
    public PricingController(PricingService pricingService, PackageService packageService) {
        this.pricingService = pricingService;
        this.packageService = packageService;
    }

    @PostMapping("/calculate")
    public PricingResponse calculate(@RequestBody PricingRequest request) {
        return pricingService.calculate(request);
    }

    @PostMapping("/compare")
    public List<PackagePlan> compare(
            @RequestParam Long destinationId,
            @RequestParam Integer numDays,
            @RequestParam(defaultValue = "NORMAL") String season,
            @RequestParam(defaultValue = "0") Double budget) {
        return packageService.generateComparisonPlans(destinationId, numDays, season, budget);
    }
}
