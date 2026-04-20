package com.re.it210hackathon.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.beans.factory.annotation.Value;

public class Attraction {
    private Long id;

    @NotBlank(message = "Không được để trống")
    @Size(min = 10, max = 200, message = "Độ dài từ 10 đến 200 ký tự")
    private String name;

    @NotBlank(message = "Không được để trống")
    private String location;
    private String description;

    // phải là số thực, từ 1.0 đến 5.0

    @Size(min = 1, max = 5, message = "Giá trị từ 1.0 đến 5.0")
    private Double rating;
    private String coverImage;

    public Attraction() {
    }

    public Attraction(Long id, String name, String location, String description, Double rating, String coverImage) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
        this.rating = rating;
        this.coverImage = coverImage;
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }
}
