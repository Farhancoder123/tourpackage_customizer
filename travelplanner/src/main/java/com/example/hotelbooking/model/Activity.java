package com.example.hotelbooking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "activities")
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Double cost;

    @Column
    private Double rating;

    @Column
    private String category;

    @Column(length = 500)
    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_id", nullable = false)
    private Destination destination;

    public Activity() {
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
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
        private final Activity a = new Activity();

        public Builder name(String v) {
            a.setName(v);
            return this;
        }

        public Builder description(String v) {
            a.setDescription(v);
            return this;
        }

        public Builder cost(Double v) {
            a.setCost(v);
            return this;
        }

        public Builder rating(Double v) {
            a.setRating(v);
            return this;
        }

        public Builder category(String v) {
            a.setCategory(v);
            return this;
        }

        public Builder imageUrl(String v) {
            a.setImageUrl(v);
            return this;
        }

        public Builder destination(Destination v) {
            a.setDestination(v);
            return this;
        }

        public Activity build() {
            return a;
        }
    }
}
