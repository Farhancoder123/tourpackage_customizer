package com.example.hotelbooking.dto;

import java.util.List;

public class PricingRequest {
    private Long destinationId;
    private Long hotelId;
    private String transportMode;
    private String season;
    private Integer numDays;
    private List<Long> activityIds;
    private String couponCode;
    private Double budget;

    public PricingRequest() {
    }

    public Long getDestinationId() {
        return destinationId;
    }

    public void setDestinationId(Long destinationId) {
        this.destinationId = destinationId;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }

    public String getTransportMode() {
        return transportMode;
    }

    public void setTransportMode(String transportMode) {
        this.transportMode = transportMode;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    public Integer getNumDays() {
        return numDays;
    }

    public void setNumDays(Integer numDays) {
        this.numDays = numDays;
    }

    public List<Long> getActivityIds() {
        return activityIds;
    }

    public void setActivityIds(List<Long> activityIds) {
        this.activityIds = activityIds;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public void setCouponCode(String couponCode) {
        this.couponCode = couponCode;
    }

    public Double getBudget() {
        return budget;
    }

    public void setBudget(Double budget) {
        this.budget = budget;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final PricingRequest r = new PricingRequest();

        public Builder destinationId(Long v) {
            r.setDestinationId(v);
            return this;
        }

        public Builder hotelId(Long v) {
            r.setHotelId(v);
            return this;
        }

        public Builder transportMode(String v) {
            r.setTransportMode(v);
            return this;
        }

        public Builder season(String v) {
            r.setSeason(v);
            return this;
        }

        public Builder numDays(Integer v) {
            r.setNumDays(v);
            return this;
        }

        public Builder activityIds(List<Long> v) {
            r.setActivityIds(v);
            return this;
        }

        public Builder couponCode(String v) {
            r.setCouponCode(v);
            return this;
        }

        public Builder budget(Double v) {
            r.setBudget(v);
            return this;
        }

        public PricingRequest build() {
            return r;
        }
    }
}
