package com.example.hotelbooking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "saved_packages")
public class SavedPackage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column(columnDefinition = "TEXT")
    private String packageJson;

    @Column
    private String createdAt;

    public SavedPackage() {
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

    public String getPackageJson() {
        return packageJson;
    }

    public void setPackageJson(String packageJson) {
        this.packageJson = packageJson;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final SavedPackage sp = new SavedPackage();

        public Builder name(String v) {
            sp.setName(v);
            return this;
        }

        public Builder packageJson(String v) {
            sp.setPackageJson(v);
            return this;
        }

        public Builder createdAt(String v) {
            sp.setCreatedAt(v);
            return this;
        }

        public SavedPackage build() {
            return sp;
        }
    }
}
