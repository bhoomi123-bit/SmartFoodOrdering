package com.example.SmartFoodOrdering.service;




import com.example.SmartFoodOrdering.model.FoodItem;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class NonVegFoodService implements FoodService {

    @Override
    public FoodItem getFoodDetails() {

        return new FoodItem(
                "Non-Vegetarian",
                "Chicken Biryani",
                280,
                "Available"
        );
    }
}

