package com.example.hotelbooking.dto;

import java.util.List;

public class RecommendationResponse {
    private Long recommendedHotelId;
    private String recommendedHotelName;
    private String recommendedHotelType;
    private Double recommendedHotelPrice;
    private Double recommendedHotelRating;
    private String recommendedTransport;
    private List<Long> recommendedActivityIds;
    private List<String> recommendedActivityNames;
    private PricingResponse estimatedPricing;
    private String message;

    public RecommendationResponse() {
    }

    public Long getRecommendedHotelId() {
        return recommendedHotelId;
    }

    public void setRecommendedHotelId(Long v) {
        this.recommendedHotelId = v;
    }

    public String getRecommendedHotelName() {
        return recommendedHotelName;
    }

    public void setRecommendedHotelName(String v) {
        this.recommendedHotelName = v;
    }

    public String getRecommendedHotelType() {
        return recommendedHotelType;
    }

    public void setRecommendedHotelType(String v) {
        this.recommendedHotelType = v;
    }

    public Double getRecommendedHotelPrice() {
        return recommendedHotelPrice;
    }

    public void setRecommendedHotelPrice(Double v) {
        this.recommendedHotelPrice = v;
    }

    public Double getRecommendedHotelRating() {
        return recommendedHotelRating;
    }

    public void setRecommendedHotelRating(Double v) {
        this.recommendedHotelRating = v;
    }

    public String getRecommendedTransport() {
        return recommendedTransport;
    }

    public void setRecommendedTransport(String v) {
        this.recommendedTransport = v;
    }

    public List<Long> getRecommendedActivityIds() {
        return recommendedActivityIds;
    }

    public void setRecommendedActivityIds(List<Long> v) {
        this.recommendedActivityIds = v;
    }

    public List<String> getRecommendedActivityNames() {
        return recommendedActivityNames;
    }

    public void setRecommendedActivityNames(List<String> v) {
        this.recommendedActivityNames = v;
    }

    public PricingResponse getEstimatedPricing() {
        return estimatedPricing;
    }

    public void setEstimatedPricing(PricingResponse v) {
        this.estimatedPricing = v;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String v) {
        this.message = v;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final RecommendationResponse r = new RecommendationResponse();

        public Builder recommendedHotelId(Long v) {
            r.setRecommendedHotelId(v);
            return this;
        }

        public Builder recommendedHotelName(String v) {
            r.setRecommendedHotelName(v);
            return this;
        }

        public Builder recommendedHotelType(String v) {
            r.setRecommendedHotelType(v);
            return this;
        }

        public Builder recommendedHotelPrice(Double v) {
            r.setRecommendedHotelPrice(v);
            return this;
        }

        public Builder recommendedHotelRating(Double v) {
            r.setRecommendedHotelRating(v);
            return this;
        }

        public Builder recommendedTransport(String v) {
            r.setRecommendedTransport(v);
            return this;
        }

        public Builder recommendedActivityIds(List<Long> v) {
            r.setRecommendedActivityIds(v);
            return this;
        }

        public Builder recommendedActivityNames(List<String> v) {
            r.setRecommendedActivityNames(v);
            return this;
        }

        public Builder estimatedPricing(PricingResponse v) {
            r.setEstimatedPricing(v);
            return this;
        }

        public Builder message(String v) {
            r.setMessage(v);
            return this;
        }

        public RecommendationResponse build() {
            return r;
        }
    }
}
