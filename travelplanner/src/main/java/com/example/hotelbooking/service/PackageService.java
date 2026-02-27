package com.example.hotelbooking.service;

import com.example.hotelbooking.dto.*;
import com.example.hotelbooking.model.Activity;
import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.model.Hotel.HotelType;
import com.example.hotelbooking.model.SavedPackage;
import com.example.hotelbooking.repository.ActivityRepository;
import com.example.hotelbooking.repository.HotelRepository;
import com.example.hotelbooking.repository.SavedPackageRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class PackageService {

        private final HotelRepository hotelRepository;
        private final ActivityRepository activityRepository;
        private final PricingService pricingService;
        private final SavedPackageRepository savedPackageRepository;
        private final ObjectMapper objectMapper;

        @Autowired
        public PackageService(HotelRepository hotelRepository,
                        ActivityRepository activityRepository,
                        PricingService pricingService,
                        SavedPackageRepository savedPackageRepository,
                        ObjectMapper objectMapper) {
                this.hotelRepository = hotelRepository;
                this.activityRepository = activityRepository;
                this.pricingService = pricingService;
                this.savedPackageRepository = savedPackageRepository;
                this.objectMapper = objectMapper;
        }

        public List<PackagePlan> generateComparisonPlans(Long destinationId, Integer numDays,
                        String season, Double budget) {
                List<PackagePlan> plans = new ArrayList<>();
                plans.add(buildPlan("Budget Plan", "BUDGET", HotelType.BUDGET, "BUS", destinationId, numDays, season,
                                budget, 2, "Budget Friendly"));
                plans.add(buildPlan("Balanced Plan", "BALANCED", HotelType.STANDARD, "TRAIN", destinationId, numDays,
                                season, budget, 4, "Most Popular"));
                plans.add(buildPlan("Luxury Plan", "LUXURY", HotelType.LUXURY, "FLIGHT", destinationId, numDays, season,
                                budget, 6, "Premium Experience"));

                PackagePlan bestValue = plans.stream()
                                .filter(p -> !Boolean.TRUE.equals(p.getPricing().getOverBudget()))
                                .reduce((a, b) -> a.getPricing().getTotalCost() > b.getPricing().getTotalCost() ? a : b)
                                .orElse(plans.get(0));
                bestValue.setRecommended(true);
                return plans;
        }

        private PackagePlan buildPlan(String planName, String planType, HotelType hotelType,
                        String transport, Long destId, int days,
                        String season, double budget, int maxActivities, String badge) {
                List<Hotel> hotels = hotelRepository.findByDestinationIdAndType(destId, hotelType);
                Hotel hotel = hotels.isEmpty() ? null
                                : hotels.stream().max((a, b) -> Double.compare(a.getRating(), b.getRating()))
                                                .orElse(hotels.get(0));

                List<Activity> activities = activityRepository.findByDestinationIdOrderByRatingDesc(destId);
                List<Long> actIds = new ArrayList<>();
                List<String> actNames = new ArrayList<>();
                int count = 0;
                for (Activity a : activities) {
                        if (count >= maxActivities)
                                break;
                        actIds.add(a.getId());
                        actNames.add(a.getName());
                        count++;
                }

                PricingRequest req = PricingRequest.builder()
                                .destinationId(destId)
                                .hotelId(hotel != null ? hotel.getId() : null)
                                .transportMode(transport)
                                .season(season)
                                .numDays(days)
                                .activityIds(actIds)
                                .budget(budget)
                                .build();

                PricingResponse pricing = pricingService.calculate(req);

                return PackagePlan.builder()
                                .planName(planName)
                                .planType(planType)
                                .hotelId(hotel != null ? hotel.getId() : null)
                                .hotelName(hotel != null ? hotel.getName() : "N/A")
                                .hotelType(hotelType.name())
                                .hotelPricePerNight(hotel != null ? hotel.getPricePerNight() : 0)
                                .hotelRating(hotel != null ? hotel.getRating() : 0)
                                .transportMode(transport)
                                .activityIds(actIds)
                                .activityNames(actNames)
                                .pricing(pricing)
                                .recommended(false)
                                .badge(badge)
                                .build();
        }

        public Long savePackage(String name, Object packageData) {
                try {
                        String json = objectMapper.writeValueAsString(packageData);
                        SavedPackage saved = SavedPackage.builder()
                                        .name(name)
                                        .packageJson(json)
                                        .createdAt(LocalDateTime.now()
                                                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")))
                                        .build();
                        savedPackageRepository.save(saved);
                        return saved.getId();
                } catch (Exception e) {
                        throw new RuntimeException("Failed to save package: " + e.getMessage());
                }
        }

        public SavedPackage loadPackage(Long id) {
                return savedPackageRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Package not found with id: " + id));
        }
}
