package com.example.hotelbooking.dto;

public class RecommendationRequest {
    private Long destinationId;
    private Double budget;
    private Integer numDays;
    private String season;

    public RecommendationRequest() {
    }

    public Long getDestinationId() {
        return destinationId;
    }

    public void setDestinationId(Long v) {
        this.destinationId = v;
    }

    public Double getBudget() {
        return budget;
    }

    public void setBudget(Double v) {
        this.budget = v;
    }

    public Integer getNumDays() {
        return numDays;
    }

    public void setNumDays(Integer v) {
        this.numDays = v;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String v) {
        this.season = v;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final RecommendationRequest r = new RecommendationRequest();

        public Builder destinationId(Long v) {
            r.setDestinationId(v);
            return this;
        }

        public Builder budget(Double v) {
            r.setBudget(v);
            return this;
        }

        public Builder numDays(Integer v) {
            r.setNumDays(v);
            return this;
        }

        public Builder season(String v) {
            r.setSeason(v);
            return this;
        }

        public RecommendationRequest build() {
            return r;
        }
    }
}
