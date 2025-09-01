#Assignment 10 - Meal Planner Application
A Spring Boot application that integrates with the Spoonacular API to generate daily and weekly meal plans based on dietary preferences and calorie requirements.

##Features
Daily Meal Plans: Generate meal plans for a single day

Weekly Meal Plans: Generate meal plans for an entire week

Dietary Customization: Support for various diets (vegetarian, vegan, gluten-free, etc.)

Calorie Targeting: Set specific calorie targets for meals

Food Exclusions: Exclude specific ingredients or food types

##Technologies Used
Java 11

Spring Boot 2.7.18

Spring Web

RestTemplate for API communication

Maven for dependency management

Spoonacular API for meal plan data

API Endpoints
Get Weekly Meal Plan
text
GET /mealplanner/week?numCalories={calories}&diet={diet}&exclusions={exclusions}
Get Daily Meal Plan
text
GET /mealplanner/day?numCalories={calories}&diet={diet}&exclusions={exclusions}
Query Parameters
numCalories (optional): Target daily calorie intake

diet (optional): Dietary preference (e.g., vegetarian, vegan, glutenfree)

exclusions (optional): Comma-separated list of ingredients to exclude

##Setup Instructions
Prerequisites
Java 11 JDK

Maven 3.6+

Spoonacular API key

##Installation
Clone the repository

bash
git clone https://github.com/your-username/assignment10.git
cd assignment10
Configure API key

Edit src/main/resources/application.properties

Replace spoonacular.api.key=your_api_key_here with your actual Spoonacular API key

##Build the application

bash
mvn clean install
Run the application

bash
mvn spring-boot:run
The application will start on http://localhost:8080

Usage Examples
Get vegetarian weekly meal plan with 2000 calories
bash
curl "http://localhost:8080/mealplanner/week?numCalories=2000&diet=vegetarian"
Get daily meal plan excluding shellfish and dairy
bash
curl "http://localhost:8080/mealplanner/day?numCalories=1800&exclusions=shellfish,dairy"
Get keto diet weekly plan
bash
curl "http://localhost:8080/mealplanner/week?diet=ketogenic&numCalories=2200"
###Project Structure
text
src/main/java/com/coderscampus/assignment10/
├── Assignment10Application.java     # Main application class
├── config/
│   └── RestTemplateConfig.java      # RestTemplate configuration
├── dto/
│   ├── DayResponse.java             # Daily meal plan response DTO
│   └── WeekResponse.java            # Weekly meal plan response DTO
├── service/
│   └── SpoonacularService.java      # Spoonacular API service
└── web/
└── MealPlannerController.java   # REST controller
##Configuration
The application uses external configuration in application.properties:

properties
# Spoonacular API Configuration
spoonacular.urls.base=https://api.spoonacular.com
spoonacular.urls.mealplan=/mealplanner/generate
spoonacular.api.key=your_api_key_here

# Server Configuration
server.port=8080
spring.application.name=assignment10
API Response Format
Daily Response Example
json
{
"meals": [
{
"id": 12345,
"imageType": "jpg",
"title": "Vegetarian Meal",
"readyInMinutes": 30,
"servings": 2,
"sourceUrl": "https://example.com/recipe"
}
],
"nutrients": {
"calories": 2000.0,
"protein": 150.0,
"fat": 70.0,
"carbohydrates": 200.0
}
}
Weekly Response Example
json
{
"week": {
"monday": {
"meals": [...],
"nutrients": {...}
},
"tuesday": {
"meals": [...],
"nutrients": {...}
}
// ... other days
}
}
Supported Diet Types
vegetarian

vegan

glutenfree

ketogenic

mediterranean

paleo

###Acknowledgments
Spoonacular API for providing meal plan data

CodersCampus for the assignment requirements

Spring Boot framework



