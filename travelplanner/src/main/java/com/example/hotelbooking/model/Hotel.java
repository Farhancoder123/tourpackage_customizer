package com.example.hotelbooking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hotels")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HotelType type;

    @Column(nullable = false)
    private Double pricePerNight;

    @Column
    private Double rating;

    @Column(length = 500)
    private String amenities;

    @Column(length = 500)
    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_id", nullable = false)
    private Destination destination;

    public enum HotelType {
        BUDGET, STANDARD, LUXURY
    }

    public Hotel() {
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

    public HotelType getType() {
        return type;
    }

    public void setType(HotelType type) {
        this.type = type;
    }

    public Double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(Double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getAmenities() {
        return amenities;
    }

    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Destination getDestination() {
        return destination;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final Hotel h = new Hotel();

        public Builder name(String v) {
            h.setName(v);
            return this;
        }

        public Builder type(HotelType v) {
            h.setType(v);
            return this;
        }

        public Builder pricePerNight(Double v) {
            h.setPricePerNight(v);
            return this;
        }

        public Builder rating(Double v) {
            h.setRating(v);
            return this;
        }

        public Builder amenities(String v) {
            h.setAmenities(v);
            return this;
        }

        public Builder imageUrl(String v) {
            h.setImageUrl(v);
            return this;
        }

        public Builder destination(Destination v) {
            h.setDestination(v);
            return this;
        }

        public Hotel build() {
            return h;
        }
    }
}
