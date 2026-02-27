package com.example.hotelbooking.controller;

import com.example.hotelbooking.model.Coupon;
import com.example.hotelbooking.model.SavedPackage;
import com.example.hotelbooking.repository.CouponRepository;
import com.example.hotelbooking.service.PackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
public class PackageController {

    private final CouponRepository couponRepository;
    private final PackageService packageService;

    @Autowired
    public PackageController(CouponRepository couponRepository, PackageService packageService) {
        this.couponRepository = couponRepository;
        this.packageService = packageService;
    }

    @PostMapping("/api/coupons/apply")
    public Map<String, Object> applyCoupon(@RequestBody Map<String, String> body) {
        String code = body.getOrDefault("code", "").trim().toUpperCase();
        Optional<Coupon> coupon = couponRepository.findByCodeIgnoreCaseAndActiveTrue(code);
        Map<String, Object> result = new HashMap<>();
        if (coupon.isPresent()) {
            result.put("valid", true);
            result.put("discountPercent", coupon.get().getDiscountPercent());
            result.put("description", coupon.get().getDescription());
            result.put("code", coupon.get().getCode());
        } else {
            result.put("valid", false);
        }
        return result;
    }

    @PostMapping("/api/packages/save")
    public Map<String, Object> savePackage(@RequestBody Map<String, Object> body) {
        String name = (String) body.getOrDefault("name", "My Package");
        Long id = packageService.savePackage(name, body);
        Map<String, Object> result = new HashMap<>();
        result.put("id", id);
        result.put("message", "Package saved successfully");
        return result;
    }

    @GetMapping("/api/packages/{id}")
    public Map<String, Object> loadPackage(@PathVariable Long id) {
        SavedPackage pkg = packageService.loadPackage(id);
        Map<String, Object> result = new HashMap<>();
        result.put("id", pkg.getId());
        result.put("name", pkg.getName());
        result.put("packageJson", pkg.getPackageJson());
        result.put("createdAt", pkg.getCreatedAt());
        return result;
    }
}
