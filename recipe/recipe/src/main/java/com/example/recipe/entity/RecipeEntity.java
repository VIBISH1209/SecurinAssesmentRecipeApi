package com.example.recipe.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="Recipe")
public class RecipeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    private Float rating;

    private Integer prepTime;

    private Integer cookTime;

    private int totalTime;

    @Column(columnDefinition = "TEXT",length = 3000)
    private String description;

    @Embedded
    private Nutrient nutrients;

    private String serves;

    private String cuisine;
    public RecipeEntity(){}
    public RecipeEntity(Integer id, String title, Float rating, Integer prepTime, Integer cookTime, String description, Nutrient nutrients,String serves,int totalTime,String cuisine) {
        this.id = id;
        this.title = title;
        this.rating = rating;
        this.prepTime = prepTime;
        this.cookTime = cookTime;
        this.description = description;
        this.nutrients = nutrients;
        this.serves=serves;
        this.totalTime=totalTime;
        this.cuisine=cuisine;
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public int getTotalTime() {
        return totalTime;
    }

    public void setTotalTime(int totalTime) {
        this.totalTime = totalTime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Float getRating() {
        return rating;
    }

    public void setRating(Float rating) {
        this.rating = rating;
    }

    public Integer getPrepTime() {
        return prepTime;
    }

    public void setPrepTime(Integer prepTime) {
        this.prepTime = prepTime;
    }

    public Integer getCookTime() {
        return cookTime;
    }

    public void setCookTime(Integer cookTime) {
        this.cookTime = cookTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Nutrient getNutrients() {
        return nutrients;
    }

    public void setNutrients(Nutrient nutrients) {
        this.nutrients = nutrients;
    }

    public String getServes() {
        return serves;
    }

    public void setServes(String serves) {
        this.serves = serves;
    }
}
