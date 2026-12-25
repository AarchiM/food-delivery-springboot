package com.practice.restAPICode.service;

import com.practice.restAPICode.model.Food;
import com.practice.restAPICode.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class FoodService {
    @Autowired
    private FoodRepository fRepo;
    public List<Food> getFoodsList(){
        return fRepo.findAll();
    }

    public Food getFood(int fId) {
        return fRepo.findById(fId).orElse(null);
    }

    public void addFood(Food food) {
        fRepo.save(food);
    }

    public void updateFood(Food food) {
        fRepo.save(food);
    }

    public void deleteFood(int fId) {
        Food d = fRepo.findById(fId).orElse(null);
        if (d !=  null){
            fRepo.delete(d);
        }
    }

    public List<Food> searchFoods(String keyword) {
        return fRepo.findByFoodNameContainingIgnoreCase(keyword);
    }
}
