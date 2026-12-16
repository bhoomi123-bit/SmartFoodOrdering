package com.example.SmartFoodOrdering.service;

import com.example.SmartFoodOrdering.model.FoodItem;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class VegFoodService implements FoodService{
    @Override
    public FoodItem getFoodDetails() {

        return new FoodItem(
                "Vegetarian",
                "Paneer Butter Masala",
                220,
                "Available"
        );
    }

}
