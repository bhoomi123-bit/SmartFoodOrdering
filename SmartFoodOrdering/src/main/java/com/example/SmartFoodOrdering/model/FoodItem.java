package com.example.SmartFoodOrdering.model;



public class FoodItem {

    private String foodType;
    private String foodName;
    private int price;
    private String availability;

    public FoodItem(String foodType, String foodName,
                    int price, String availability) {

        this.foodType = foodType;
        this.foodName = foodName;
        this.price = price;
        this.availability = availability;
    }

    public String getFoodType() {
        return foodType;
    }

    public String getFoodName() {
        return foodName;
    }

    public int getPrice() {
        return price;
    }

    public String getAvailability() {
        return availability;
    }
}

