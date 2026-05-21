package com.example.mini_project_ss6.dto;

public class CourseResponseDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String imageUrl;

    // Constructors
    public CourseResponseDTO(Long id, String name, String description, Double price, String imageUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Double getPrice() { return price; }
    public String getImageUrl() { return imageUrl; }
}
