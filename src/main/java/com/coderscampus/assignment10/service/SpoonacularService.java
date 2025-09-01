package com.coderscampus.assignment10.service;

import com.coderscampus.assignment10.dto.DayResponse;
import com.coderscampus.assignment10.dto.WeekResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class SpoonacularService {

    @Value("${spoonacular.urls.base}")
    private String baseUrl;

    @Value("${spoonacular.urls.mealplan}")
    private String mealPlanUrl;

    @Value("${spoonacular.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate;

    public SpoonacularService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ResponseEntity<WeekResponse> getWeekMeals(String numCalories, String diet, String exclusions) {
        String url = buildUrl("week", numCalories, diet, exclusions);
        return restTemplate.getForEntity(url, WeekResponse.class);
    }

    public ResponseEntity<DayResponse> getDayMeals(String numCalories, String diet, String exclusions) {
        String url = buildUrl("day", numCalories, diet, exclusions);
        return restTemplate.getForEntity(url, DayResponse.class);
    }

    private String buildUrl(String timeFrame, String numCalories, String diet, String exclusions) {
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromHttpUrl(baseUrl + mealPlanUrl)
                .queryParam("timeFrame", timeFrame)
                .queryParam("apiKey", apiKey);

        if (numCalories != null && !numCalories.isEmpty()) {
            builder.queryParam("targetCalories", Integer.parseInt(numCalories));
        }

        if (diet != null && !diet.isEmpty()) {
            builder.queryParam("diet", diet);
        }

        if (exclusions != null && !exclusions.isEmpty()) {
            builder.queryParam("exclude", exclusions);
        }

        return builder.toUriString();
    }
}