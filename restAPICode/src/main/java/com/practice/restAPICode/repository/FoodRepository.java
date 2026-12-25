package com.practice.restAPICode.repository;

import com.practice.restAPICode.model.Food;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class FoodRepository {
    List<Food> foodList = new ArrayList<>(Arrays.asList(
            new Food(1, "Margherita Pizza", 299, 15, "Classic cheese pizza with fresh basil and tomato sauce"),
            new Food(2, "Paneer Tikka Roll", 180, 25, "Grilled spiced paneer wrapped in a flaky paratha with mint chutney"),
            new Food(3, "Chicken Biryani", 340, 12, "Fragrant basmati rice cooked with tender chicken and aromatic spices"),
            new Food(4, "Veg Hakka Noodles", 210, 20, "Stir-fried noodles with crunchy vegetables and soy sauce"),
            new Food(5, "Masala Dosa", 120, 30, "Crispy rice crepe stuffed with spiced potato filling, served with sambar"),
            new Food(6, "Classic Cheeseburger", 199, 18, "Juicy patty with melted cheddar, lettuce, tomato, and house mayo"),
            new Food(7, "Cold Coffee", 140, 40, "Chilled blended coffee topped with chocolate syrup"),
            new Food(8, "Chocolate Brownie", 150, 22, "Warm fudgy walnut brownie served with vanilla glaze")
    ));

    public List<Food> getFoodsList(){
        return foodList;
    }

    public Food getFood(int foodId) {
        return foodList.stream().filter(f -> f.getFId()==foodId).findAny().orElse(null);
    }

    public void addFood(Food food) {
        foodList.add(food);
    }

    public void updateFood(Food food) {
        foodList.stream().filter((f) -> food.getFId()==f.getFId()).map((f) -> {
            f.setFId(food.getFId());
            f.setFName(food.getFName());
            f.setFDescription(food.getFDescription());
            f.setFPrice(food.getFPrice());
            f.setFQuantity(food.getFQuantity());

            return f;
        }).findFirst();
    }

    public void deleteFood(int foodId) {
        for (Food food: foodList){
            if(food.getFId() == foodId){
                foodList.remove(food);
                break;
            }
        }
    }
}
