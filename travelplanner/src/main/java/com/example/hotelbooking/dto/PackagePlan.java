package com.example.hotelbooking.dto;

import java.util.List;

public class PackagePlan {
    private String planName;
    private String planType;
    private Long hotelId;
    private String hotelName;
    private String hotelType;
    private Double hotelPricePerNight;
    private Double hotelRating;
    private String transportMode;
    private List<Long> activityIds;
    private List<String> activityNames;
    private PricingResponse pricing;
    private Boolean recommended;
    private String badge;

    public PackagePlan() {
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String v) {
        this.planName = v;
    }

    public String getPlanType() {
        return planType;
    }

    public void setPlanType(String v) {
        this.planType = v;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long v) {
        this.hotelId = v;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String v) {
        this.hotelName = v;
    }

    public String getHotelType() {
        return hotelType;
    }

    public void setHotelType(String v) {
        this.hotelType = v;
    }

    public Double getHotelPricePerNight() {
        return hotelPricePerNight;
    }

    public void setHotelPricePerNight(Double v) {
        this.hotelPricePerNight = v;
    }

    public Double getHotelRating() {
        return hotelRating;
    }

    public void setHotelRating(Double v) {
        this.hotelRating = v;
    }

    public String getTransportMode() {
        return transportMode;
    }

    public void setTransportMode(String v) {
        this.transportMode = v;
    }

    public List<Long> getActivityIds() {
        return activityIds;
    }

    public void setActivityIds(List<Long> v) {
        this.activityIds = v;
    }

    public List<String> getActivityNames() {
        return activityNames;
    }

    public void setActivityNames(List<String> v) {
        this.activityNames = v;
    }

    public PricingResponse getPricing() {
        return pricing;
    }

    public void setPricing(PricingResponse v) {
        this.pricing = v;
    }

    public Boolean getRecommended() {
        return recommended;
    }

    public void setRecommended(Boolean v) {
        this.recommended = v;
    }

    public String getBadge() {
        return badge;
    }

    public void setBadge(String v) {
        this.badge = v;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final PackagePlan p = new PackagePlan();

        public Builder planName(String v) {
            p.setPlanName(v);
            return this;
        }

        public Builder planType(String v) {
            p.setPlanType(v);
            return this;
        }

        public Builder hotelId(Long v) {
            p.setHotelId(v);
            return this;
        }

        public Builder hotelName(String v) {
            p.setHotelName(v);
            return this;
        }

        public Builder hotelType(String v) {
            p.setHotelType(v);
            return this;
        }

        public Builder hotelPricePerNight(Double v) {
            p.setHotelPricePerNight(v);
            return this;
        }

        public Builder hotelRating(Double v) {
            p.setHotelRating(v);
            return this;
        }

        public Builder transportMode(String v) {
            p.setTransportMode(v);
            return this;
        }

        public Builder activityIds(List<Long> v) {
            p.setActivityIds(v);
            return this;
        }

        public Builder activityNames(List<String> v) {
            p.setActivityNames(v);
            return this;
        }

        public Builder pricing(PricingResponse v) {
            p.setPricing(v);
            return this;
        }

        public Builder recommended(Boolean v) {
            p.setRecommended(v);
            return this;
        }

        public Builder badge(String v) {
            p.setBadge(v);
            return this;
        }

        public PackagePlan build() {
            return p;
        }
    }
}
