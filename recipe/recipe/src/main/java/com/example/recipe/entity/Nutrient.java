package com.example.recipe.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import org.springframework.stereotype.Component;

@Embeddable

public class Nutrient {

    private String calories;
    private String carboHydratesContent;

    private String proteinContent;

    private String fatContent;

    public Nutrient(){}
    public Nutrient(String calories, String carboHydratesContent, String proteinContent, String fatContent) {
        this.calories = calories;
       this.carboHydratesContent = carboHydratesContent;
        this.proteinContent = proteinContent;
        this.fatContent = fatContent;
    }

    public String getCalories() {
        return calories;
    }

    public void setCalories(String calories) {
        this.calories = calories;
    }

    public String getCarboHydratesContent() {
        return carboHydratesContent;
    }

    public void setCarboHydratesContent(String carboHydratesContent) {
        this.carboHydratesContent = carboHydratesContent;
    }

    public String getProteinContent() {
        return proteinContent;
    }

    public void setProteinContent(String proteinContent) {
        this.proteinContent = proteinContent;
    }

    public String getFatContent() {
        return fatContent;
    }

    public void setFatContent(String fatContent) {
        this.fatContent = fatContent;
    }
}
