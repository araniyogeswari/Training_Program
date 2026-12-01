
package com.example.welcomeapi;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class FoodController {

    List<Food> foods = new ArrayList<>();

    public FoodController() {
        foods.add(new Food(101, "Chicken Biryani", "Non-Veg", 180));
        foods.add(new Food(102, "Veg Fried Rice", "Veg", 120));
        foods.add(new Food(103, "Paneer Pizza", "Veg", 200));
        foods.add(new Food(104, "Chicken Burger", "Non-Veg", 150));
    }

    @GetMapping("/foods")
    public List<Food> getAllFoods() {
        return foods;
    }

    @GetMapping("/foods/{id}")
    public ResponseEntity<?> getFoodById(@PathVariable int id) {
        for (Food food : foods) {
            if (food.getFoodId() == id) {
                return ResponseEntity.ok(food);
            }
        }
        return ResponseEntity.status(404).body("Food item not found");
    }

    @GetMapping("/foods/category")
    public List<Food> getFoodByCategory(@RequestParam String category) {
        List<Food> result = new ArrayList<>();

        for (Food food : foods) {
            if (food.getCategory().equalsIgnoreCase(category)) {
                result.add(food);
            }
        }

        return result;
    }

    @PostMapping("/foods")
    public String addFood(@RequestBody Food food) {
        foods.add(food);
        return "Food item added successfully";
    }

    @PutMapping("/foods/{id}")
    public ResponseEntity<String> updateFood(
            @PathVariable int id,
            @RequestBody Food updatedFood) {

        for (Food food : foods) {
            if (food.getFoodId() == id) {
                food.setFoodName(updatedFood.getFoodName());
                food.setCategory(updatedFood.getCategory());
                food.setPrice(updatedFood.getPrice());

                return ResponseEntity.ok("Food item updated successfully");
            }
        }

        return ResponseEntity.status(404).body("Food item not found");
    }

    @DeleteMapping("/foods/{id}")
    public ResponseEntity<String> deleteFood(@PathVariable int id) {
        boolean removed = foods.removeIf(food -> food.getFoodId() == id);

        if (removed) {
            return ResponseEntity.ok("Food item deleted successfully");
        }

        return ResponseEntity.status(404).body("Food item not found");
    }
}
