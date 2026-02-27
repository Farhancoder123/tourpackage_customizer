package com.example.hotelbooking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "coupons")
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private Double discountPercent;

    @Column(nullable = false)
    private Boolean active;

    @Column
    private String description;

    public Coupon() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Double discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final Coupon c = new Coupon();

        public Builder code(String v) {
            c.setCode(v);
            return this;
        }

        public Builder discountPercent(Double v) {
            c.setDiscountPercent(v);
            return this;
        }

        public Builder active(Boolean v) {
            c.setActive(v);
            return this;
        }

        public Builder description(String v) {
            c.setDescription(v);
            return this;
        }

        public Coupon build() {
            return c;
        }
    }
}
