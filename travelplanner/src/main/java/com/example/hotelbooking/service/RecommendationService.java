package com.example.hotelbooking.service;

import com.example.hotelbooking.dto.*;
import com.example.hotelbooking.model.Activity;
import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.repository.ActivityRepository;
import com.example.hotelbooking.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RecommendationService {

    private final HotelRepository hotelRepository;
    private final ActivityRepository activityRepository;
    private final PricingService pricingService;

    @Autowired
    public RecommendationService(HotelRepository hotelRepository,
            ActivityRepository activityRepository,
            PricingService pricingService) {
        this.hotelRepository = hotelRepository;
        this.activityRepository = activityRepository;
        this.pricingService = pricingService;
    }

    public RecommendationResponse recommend(RecommendationRequest req) {
        Long destId = req.getDestinationId();
        double budget = req.getBudget() != null ? req.getBudget() : 0.0;
        int days = req.getNumDays() != null ? req.getNumDays() : 3;
        String season = req.getSeason() != null ? req.getSeason() : "NORMAL";

        double seasonMult = pricingService.getSeasonMultiplier(season);
        double transportCost = pricingService.getTransportCost("BUS");

        Hotel bestHotel = null;
        String bestTransport = "BUS";

        List<Hotel> hotelsByRating = hotelRepository.findByDestinationIdOrderByRatingDesc(destId);

        for (Hotel hotel : hotelsByRating) {
            double hotelCost = hotel.getPricePerNight() * days * seasonMult;
            if (hotelCost + transportCost <= budget * 0.75) {
                bestHotel = hotel;
                break;
            }
        }

        if (bestHotel == null && !hotelsByRating.isEmpty()) {
            bestHotel = hotelsByRating.stream()
                    .min((a, b) -> Double.compare(a.getPricePerNight(), b.getPricePerNight()))
                    .orElse(hotelsByRating.get(0));
        }

        double hotelCostForCalc = bestHotel != null ? bestHotel.getPricePerNight() * days * seasonMult : 0;
        if (budget - hotelCostForCalc > 8000) {
            bestTransport = "FLIGHT";
            transportCost = pricingService.getTransportCost("FLIGHT");
        } else if (budget - hotelCostForCalc > 4000) {
            bestTransport = "TRAIN";
            transportCost = pricingService.getTransportCost("TRAIN");
        }

        double remaining = budget - hotelCostForCalc - transportCost;
        List<Activity> allActivities = activityRepository.findByDestinationIdOrderByRatingDesc(destId);
        List<Long> actIds = new ArrayList<>();
        List<String> actNames = new ArrayList<>();

        for (Activity act : allActivities) {
            if (remaining >= act.getCost()) {
                actIds.add(act.getId());
                actNames.add(act.getName());
                remaining -= act.getCost();
            }
        }

        PricingRequest pricingReq = PricingRequest.builder()
                .destinationId(destId)
                .hotelId(bestHotel != null ? bestHotel.getId() : null)
                .transportMode(bestTransport)
                .season(season)
                .numDays(days)
                .activityIds(actIds)
                .budget(budget)
                .build();
        PricingResponse pricing = pricingService.calculate(pricingReq);

        String message = Boolean.TRUE.equals(pricing.getOverBudget())
                ? "Best available recommendation — slightly over budget by ₹" + Math.abs(pricing.getBudgetDifference())
                : "Great choice! This recommendation fits within your budget. You save ₹"
                        + pricing.getBudgetDifference();

        return RecommendationResponse.builder()
                .recommendedHotelId(bestHotel != null ? bestHotel.getId() : null)
                .recommendedHotelName(bestHotel != null ? bestHotel.getName() : "N/A")
                .recommendedHotelType(bestHotel != null ? bestHotel.getType().name() : "N/A")
                .recommendedHotelPrice(bestHotel != null ? bestHotel.getPricePerNight() : 0)
                .recommendedHotelRating(bestHotel != null ? bestHotel.getRating() : 0)
                .recommendedTransport(bestTransport)
                .recommendedActivityIds(actIds)
                .recommendedActivityNames(actNames)
                .estimatedPricing(pricing)
                .message(message)
                .build();
    }
}
