package com.practice.restAPICode.service;

import com.practice.restAPICode.model.Food;
import com.practice.restAPICode.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class FoodService {
    @Autowired
    private FoodRepository fRepo;
    public List<Food> getFoodsList(){
        return fRepo.getFoodsList();
    }

    public Food getFood(int foodId) {
        return fRepo.getFood(foodId);
    }

    public void addFood(Food food) {
        fRepo.addFood(food);
    }

    public void updateFood(Food food) {
        fRepo.updateFood(food);
    }

    public void deleteFood(int foodId) {
        fRepo.deleteFood(foodId);
    }
}
