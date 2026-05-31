package com.example.mealplanner.repository;

import com.example.mealplanner.model.Meal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MealRepository extends JpaRepository<Meal, Long> {}