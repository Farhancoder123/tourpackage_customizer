package com.example.hotelbooking.service;

import com.example.hotelbooking.dto.PricingRequest;
import com.example.hotelbooking.dto.PricingResponse;
import com.example.hotelbooking.model.Activity;
import com.example.hotelbooking.model.Coupon;
import com.example.hotelbooking.model.Destination;
import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.repository.ActivityRepository;
import com.example.hotelbooking.repository.CouponRepository;
import com.example.hotelbooking.repository.DestinationRepository;
import com.example.hotelbooking.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PricingService {

    private final DestinationRepository destinationRepository;
    private final HotelRepository hotelRepository;
    private final ActivityRepository activityRepository;
    private final CouponRepository couponRepository;

    @Autowired
    public PricingService(DestinationRepository destinationRepository,
            HotelRepository hotelRepository,
            ActivityRepository activityRepository,
            CouponRepository couponRepository) {
        this.destinationRepository = destinationRepository;
        this.hotelRepository = hotelRepository;
        this.activityRepository = activityRepository;
        this.couponRepository = couponRepository;
    }

    public static final double BUS_COST = 800.0;
    public static final double TRAIN_COST = 1800.0;
    public static final double FLIGHT_COST = 4500.0;

    public double getTransportCost(String mode) {
        if (mode == null)
            return BUS_COST;
        return switch (mode.toUpperCase()) {
            case "TRAIN" -> TRAIN_COST;
            case "FLIGHT" -> FLIGHT_COST;
            default -> BUS_COST;
        };
    }

    public double getSeasonMultiplier(String season) {
        if (season == null)
            return 1.0;
        return switch (season.toUpperCase()) {
            case "OFF_SEASON" -> 0.8;
            case "PEAK" -> 1.3;
            default -> 1.0;
        };
    }

    public String getSeasonLabel(String season) {
        if (season == null)
            return "Normal Season (1.0x)";
        return switch (season.toUpperCase()) {
            case "OFF_SEASON" -> "Off Season (0.8x discount)";
            case "PEAK" -> "Peak Season (1.3x surcharge)";
            default -> "Normal Season (1.0x)";
        };
    }

    public PricingResponse calculate(PricingRequest req) {
        int days = req.getNumDays() != null ? req.getNumDays() : 1;
        double seasonMultiplier = getSeasonMultiplier(req.getSeason());

        double baseCost = 0.0;
        if (req.getDestinationId() != null) {
            Optional<Destination> dest = destinationRepository.findById(req.getDestinationId());
            if (dest.isPresent()) {
                baseCost = dest.get().getBaseCostPerDay() * days;
            }
        }

        double hotelCost = 0.0;
        if (req.getHotelId() != null) {
            Optional<Hotel> hotel = hotelRepository.findById(req.getHotelId());
            if (hotel.isPresent()) {
                hotelCost = hotel.get().getPricePerNight() * days;
            }
        }

        double seasonalAdjustment = (hotelCost * seasonMultiplier) - hotelCost;
        double adjustedHotelCost = hotelCost + seasonalAdjustment;

        double transportCost = getTransportCost(req.getTransportMode());

        double activityCost = 0.0;
        if (req.getActivityIds() != null && !req.getActivityIds().isEmpty()) {
            for (Long actId : req.getActivityIds()) {
                Optional<Activity> act = activityRepository.findById(actId);
                if (act.isPresent()) {
                    activityCost += act.get().getCost();
                }
            }
        }

        double subtotal = baseCost + adjustedHotelCost + transportCost + activityCost;

        double couponDiscount = 0.0;
        if (req.getCouponCode() != null && !req.getCouponCode().isBlank()) {
            Optional<Coupon> coupon = couponRepository.findByCodeIgnoreCaseAndActiveTrue(req.getCouponCode());
            if (coupon.isPresent()) {
                couponDiscount = subtotal * (coupon.get().getDiscountPercent() / 100.0);
            }
        }

        double totalCost = subtotal - couponDiscount;
        double budget = req.getBudget() != null ? req.getBudget() : 0.0;
        double budgetDiff = budget - totalCost;

        return PricingResponse.builder()
                .baseCost(round(baseCost))
                .hotelCost(round(adjustedHotelCost))
                .transportCost(round(transportCost))
                .activityCost(round(activityCost))
                .seasonalAdjustment(round(seasonalAdjustment))
                .subtotal(round(subtotal))
                .couponDiscount(round(couponDiscount))
                .totalCost(round(totalCost))
                .budget(budget)
                .budgetDifference(round(budgetDiff))
                .overBudget(totalCost > budget && budget > 0)
                .seasonMultiplierLabel(getSeasonLabel(req.getSeason()))
                .build();
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
