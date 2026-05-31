package com.example.mealplanner.service;

import com.example.mealplanner.model.Meal;
import com.example.mealplanner.repository.MealRepository;
import lombok.RequiredArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MealService {

    private final MealRepository mealRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${edamam.app-id}")
    private String appId;

    @Value("${edamam.app-key}")
    private String appKey;

    @Value("${edamam.nutrition-url}")
    private String nutritionUrl;

    public Meal addMeal(String description) {
        double calories = getCaloriesFromEdamam(description);
        Meal meal = new Meal(null, description, calories);
        return mealRepository.save(meal);
    }

    public List<Meal> getAllMeals() {
        return mealRepository.findAll();
    }

    private double getCaloriesFromEdamam(String ingredient) {
        URI uri = UriComponentsBuilder
                .fromHttpUrl(nutritionUrl)
                .queryParam("app_id", appId)
                .queryParam("app_key", appKey)
                .queryParam("ingr", ingredient)
                .build()
                .toUri();

        var response = restTemplate.getForObject(uri, EdamamResponse.class);
        return response != null ? response.getCalories() : 0;
    }

    @Getter
    @Setter
    static class EdamamResponse {
        private double calories;
    }
}