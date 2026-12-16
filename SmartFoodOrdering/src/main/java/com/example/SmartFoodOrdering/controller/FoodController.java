package com.example.SmartFoodOrdering.controller;

import com.example.SmartFoodOrdering.model.FoodItem;
import com.example.SmartFoodOrdering.service.FoodRecommendationService;
import com.example.SmartFoodOrdering.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FoodController {

    private final FoodService defaultFoodService;
    private final FoodRecommendationService recommendationService;

    @Autowired
    public FoodController(
            FoodService defaultFoodService,
            FoodRecommendationService recommendationService
    ) {

        this.defaultFoodService = defaultFoodService;
        this.recommendationService = recommendationService;
    }

    // Default food details
    @GetMapping("/food/default")
    public FoodItem getDefaultFood() {

        return defaultFoodService.getFoodDetails();
    }

    // Vegetarian food details
    @GetMapping("/food/veg")
    public FoodItem getVegFood() {

        return recommendationService.getVegRecommendation();
    }

    // Non-vegetarian food details
    @GetMapping("/food/nonveg")
    public FoodItem getNonVegFood() {

        return recommendationService.getNonVegRecommendation();
    }

    // Recommended food details
    @GetMapping("/food/recommendation")
    public FoodItem getRecommendation() {

        return recommendationService.getRecommendation();
    }
}
