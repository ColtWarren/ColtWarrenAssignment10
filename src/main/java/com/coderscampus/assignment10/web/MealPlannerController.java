package com.coderscampus.assignment10.web;

import com.coderscampus.assignment10.dto.DayResponse;
import com.coderscampus.assignment10.dto.WeekResponse;
import com.coderscampus.assignment10.service.SpoonacularService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MealPlannerController {

    private final SpoonacularService spoonacularService;

    public MealPlannerController(SpoonacularService spoonacularService) {
        this.spoonacularService = spoonacularService;
    }

    @GetMapping("/mealplanner/week")
    public ResponseEntity<WeekResponse> getWeekMeals(
            @RequestParam(value = "numCalories", required = false) String numCalories,
            @RequestParam(value = "diet", required = false) String diet,
            @RequestParam(value = "exclusions", required = false) String exclusions) {

        return spoonacularService.getWeekMeals(numCalories, diet, exclusions);
    }

    @GetMapping("/mealplanner/day")
    public ResponseEntity<DayResponse> getDayMeals(
            @RequestParam(value = "numCalories", required = false) String numCalories,
            @RequestParam(value = "diet", required = false) String diet,
            @RequestParam(value = "exclusions", required = false) String exclusions) {

        return spoonacularService.getDayMeals(numCalories, diet, exclusions);
    }
}
