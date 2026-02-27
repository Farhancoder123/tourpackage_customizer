package com.example.hotelbooking.dto;

public class PricingResponse {
    private Double baseCost;
    private Double hotelCost;
    private Double transportCost;
    private Double activityCost;
    private Double seasonalAdjustment;
    private Double subtotal;
    private Double couponDiscount;
    private Double totalCost;
    private Double budget;
    private Double budgetDifference;
    private Boolean overBudget;
    private String seasonMultiplierLabel;

    public PricingResponse() {
    }

    public Double getBaseCost() {
        return baseCost;
    }

    public void setBaseCost(Double v) {
        this.baseCost = v;
    }

    public Double getHotelCost() {
        return hotelCost;
    }

    public void setHotelCost(Double v) {
        this.hotelCost = v;
    }

    public Double getTransportCost() {
        return transportCost;
    }

    public void setTransportCost(Double v) {
        this.transportCost = v;
    }

    public Double getActivityCost() {
        return activityCost;
    }

    public void setActivityCost(Double v) {
        this.activityCost = v;
    }

    public Double getSeasonalAdjustment() {
        return seasonalAdjustment;
    }

    public void setSeasonalAdjustment(Double v) {
        this.seasonalAdjustment = v;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double v) {
        this.subtotal = v;
    }

    public Double getCouponDiscount() {
        return couponDiscount;
    }

    public void setCouponDiscount(Double v) {
        this.couponDiscount = v;
    }

    public Double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(Double v) {
        this.totalCost = v;
    }

    public Double getBudget() {
        return budget;
    }

    public void setBudget(Double v) {
        this.budget = v;
    }

    public Double getBudgetDifference() {
        return budgetDifference;
    }

    public void setBudgetDifference(Double v) {
        this.budgetDifference = v;
    }

    public Boolean getOverBudget() {
        return overBudget;
    }

    public void setOverBudget(Boolean v) {
        this.overBudget = v;
    }

    public String getSeasonMultiplierLabel() {
        return seasonMultiplierLabel;
    }

    public void setSeasonMultiplierLabel(String v) {
        this.seasonMultiplierLabel = v;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final PricingResponse r = new PricingResponse();

        public Builder baseCost(Double v) {
            r.setBaseCost(v);
            return this;
        }

        public Builder hotelCost(Double v) {
            r.setHotelCost(v);
            return this;
        }

        public Builder transportCost(Double v) {
            r.setTransportCost(v);
            return this;
        }

        public Builder activityCost(Double v) {
            r.setActivityCost(v);
            return this;
        }

        public Builder seasonalAdjustment(Double v) {
            r.setSeasonalAdjustment(v);
            return this;
        }

        public Builder subtotal(Double v) {
            r.setSubtotal(v);
            return this;
        }

        public Builder couponDiscount(Double v) {
            r.setCouponDiscount(v);
            return this;
        }

        public Builder totalCost(Double v) {
            r.setTotalCost(v);
            return this;
        }

        public Builder budget(Double v) {
            r.setBudget(v);
            return this;
        }

        public Builder budgetDifference(Double v) {
            r.setBudgetDifference(v);
            return this;
        }

        public Builder overBudget(Boolean v) {
            r.setOverBudget(v);
            return this;
        }

        public Builder seasonMultiplierLabel(String v) {
            r.setSeasonMultiplierLabel(v);
            return this;
        }

        public PricingResponse build() {
            return r;
        }
    }
}
