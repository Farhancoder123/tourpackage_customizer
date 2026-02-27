package com.example.hotelbooking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "destinations")
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String state;

    @Column(nullable = false)
    private Double baseCostPerDay;

    @Column(length = 500)
    private String imageUrl;

    @Column(length = 1000)
    private String description;

    @Column
    private String bestSeason;

    @Column
    private String popularFor;

    /** Comma-separated month numbers that are PEAK (e.g. "12,1,2") */
    @Column
    private String peakMonths;

    /** Comma-separated month numbers that are OFF_SEASON (e.g. "6,7,8") */
    @Column
    private String offMonths;

    /**
     * JSON-like string: "airports:DEL|BOM|JAI;buses:ISBT Kashmiri Gate|Sarai Kale
     * Khan;cabs:City Center|Airport"
     */
    @Column(length = 1000)
    private String transportInfo;

    public Destination() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Double getBaseCostPerDay() {
        return baseCostPerDay;
    }

    public void setBaseCostPerDay(Double baseCostPerDay) {
        this.baseCostPerDay = baseCostPerDay;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBestSeason() {
        return bestSeason;
    }

    public void setBestSeason(String bestSeason) {
        this.bestSeason = bestSeason;
    }

    public String getPopularFor() {
        return popularFor;
    }

    public void setPopularFor(String popularFor) {
        this.popularFor = popularFor;
    }

    public String getPeakMonths() {
        return peakMonths;
    }

    public void setPeakMonths(String peakMonths) {
        this.peakMonths = peakMonths;
    }

    public String getOffMonths() {
        return offMonths;
    }

    public void setOffMonths(String offMonths) {
        this.offMonths = offMonths;
    }

    public String getTransportInfo() {
        return transportInfo;
    }

    public void setTransportInfo(String transportInfo) {
        this.transportInfo = transportInfo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final Destination d = new Destination();

        public Builder name(String v) {
            d.setName(v);
            return this;
        }

        public Builder state(String v) {
            d.setState(v);
            return this;
        }

        public Builder baseCostPerDay(Double v) {
            d.setBaseCostPerDay(v);
            return this;
        }

        public Builder imageUrl(String v) {
            d.setImageUrl(v);
            return this;
        }

        public Builder description(String v) {
            d.setDescription(v);
            return this;
        }

        public Builder bestSeason(String v) {
            d.setBestSeason(v);
            return this;
        }

        public Builder popularFor(String v) {
            d.setPopularFor(v);
            return this;
        }

        public Builder peakMonths(String v) {
            d.setPeakMonths(v);
            return this;
        }

        public Builder offMonths(String v) {
            d.setOffMonths(v);
            return this;
        }

        public Builder transportInfo(String v) {
            d.setTransportInfo(v);
            return this;
        }

        public Destination build() {
            return d;
        }
    }
}
