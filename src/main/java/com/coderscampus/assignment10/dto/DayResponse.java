package com.coderscampus.assignment10.dto;

import java.util.List;

public class DayResponse {
    private List<Meal> meals;
    private Nutrients nutrients;

    public DayResponse() {}

    public DayResponse(List<Meal> meals, Nutrients nutrients) {
        this.meals = meals;
        this.nutrients = nutrients;
    }

    public List<Meal> getMeals() {
        return meals;
    }

    public void setMeals(List<Meal> meals) {
        this.meals = meals;
    }

    public Nutrients getNutrients() {
        return nutrients;
    }

    public void setNutrients(Nutrients nutrients) {
        this.nutrients = nutrients;
    }

    @Override
    public String toString() {
        return "DayResponse{" +
                "meals=" + meals +
                ", nutrients=" + nutrients +
                '}';
    }

    public static class Meal {
        private Long id;
        private String imageType;
        private String title;
        private int readyInMinutes;
        private int servings;
        private String sourceUrl;

        public Meal() {}

        public Meal(Long id, String imageType, String title, int readyInMinutes, int servings, String sourceUrl) {
            this.id = id;
            this.imageType = imageType;
            this.title = title;
            this.readyInMinutes = readyInMinutes;
            this.servings = servings;
            this.sourceUrl = sourceUrl;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getImageType() {
            return imageType;
        }

        public void setImageType(String imageType) {
            this.imageType = imageType;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public int getReadyInMinutes() {
            return readyInMinutes;
        }

        public void setReadyInMinutes(int readyInMinutes) {
            this.readyInMinutes = readyInMinutes;
        }

        public int getServings() {
            return servings;
        }

        public void setServings(int servings) {
            this.servings = servings;
        }

        public String getSourceUrl() {
            return sourceUrl;
        }

        public void setSourceUrl(String sourceUrl) {
            this.sourceUrl = sourceUrl;
        }

        @Override
        public String toString() {
            return "Meal{" +
                    "id=" + id +
                    ", imageType='" + imageType + '\'' +
                    ", title='" + title + '\'' +
                    ", readyInMinutes=" + readyInMinutes +
                    ", servings=" + servings +
                    ", sourceUrl='" + sourceUrl + '\'' +
                    '}';
        }
    }

    public static class Nutrients {
        private double calories;
        private double protein;
        private double fat;
        private double carbohydrates;


        public Nutrients() {}

        public Nutrients(double calories, double protein, double fat, double carbohydrates) {
            this.calories = calories;
            this.protein = protein;
            this.fat = fat;
            this.carbohydrates = carbohydrates;
        }

        public double getCalories() {
            return calories;
        }

        public void setCalories(double calories) {
            this.calories = calories;
        }

        public double getProtein() {
            return protein;
        }

        public void setProtein(double protein) {
            this.protein = protein;
        }

        public double getFat() {
            return fat;
        }

        public void setFat(double fat) {
            this.fat = fat;
        }

        public double getCarbohydrates() {
            return carbohydrates;
        }

        public void setCarbohydrates(double carbohydrates) {
            this.carbohydrates = carbohydrates;
        }

        @Override
        public String toString() {
            return "Nutrients{" +
                    "calories=" + calories +
                    ", protein=" + protein +
                    ", fat=" + fat +
                    ", carbohydrates=" + carbohydrates +
                    '}';
        }
    }
}

