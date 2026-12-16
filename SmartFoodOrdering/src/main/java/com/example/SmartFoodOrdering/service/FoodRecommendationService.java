package com.example.SmartFoodOrdering.service;



import com.example.SmartFoodOrdering.model.FoodItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class FoodRecommendationService {

    private final FoodService vegFoodService;
    private final FoodService nonVegFoodService;

    @Autowired
    public FoodRecommendationService(

            @Qualifier("vegFoodService")
            FoodService vegFoodService,

            @Lazy
            @Qualifier("nonVegFoodService")
            FoodService nonVegFoodService
    ) {

        this.vegFoodService = vegFoodService;
        this.nonVegFoodService = nonVegFoodService;
    }

    public FoodItem getVegRecommendation() {

        return vegFoodService.getFoodDetails();
    }

    public FoodItem getNonVegRecommendation() {

        return nonVegFoodService.getFoodDetails();
    }

    public FoodItem getRecommendation() {

        return vegFoodService.getFoodDetails();
    }
}

