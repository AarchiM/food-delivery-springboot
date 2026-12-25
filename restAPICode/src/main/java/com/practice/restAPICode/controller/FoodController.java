package com.practice.restAPICode.controller;

import com.practice.restAPICode.model.Food;
import com.practice.restAPICode.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173/")
@RequestMapping("api")
class FoodController{
    @Autowired
    private FoodService service;

    @GetMapping("foods")
    public List<Food> foods(){
        return service.getFoodsList();
    }

    @GetMapping("/foods/{foodId}")
    public Food foods(@PathVariable("foodId") int foodId){
        return service.getFood(foodId);
    }

    @PostMapping("foods")
    public List<Food> addFood(@RequestBody Food food){
        service.addFood(food);
        return service.getFoodsList();
    }

    @PutMapping("foods")
    public List<Food> updateFood(@RequestBody Food food){
        service.updateFood(food);
        return service.getFoodsList();
    }

    @DeleteMapping("foods/{foodId}")
    public List<Food> deleteFood(@PathVariable("foodId") int foodId){
        service.deleteFood(foodId);
        return service.getFoodsList();
    }
}