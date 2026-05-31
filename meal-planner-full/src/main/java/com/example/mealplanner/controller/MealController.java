package com.example.mealplanner.controller;

import com.example.mealplanner.model.Meal;
import com.example.mealplanner.service.MealService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meals")
@RequiredArgsConstructor
public class MealController {

    private final MealService mealService;

    @PostMapping
    public Meal addMeal(@RequestParam String description) {
        return mealService.addMeal(description);
    }

    @GetMapping
    public List<Meal> getAllMeals() {
        return mealService.getAllMeals();
    }
}