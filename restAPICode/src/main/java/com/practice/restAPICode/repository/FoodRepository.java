package com.practice.restAPICode.repository;

import com.practice.restAPICode.model.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public interface FoodRepository extends JpaRepository<Food, Integer> {
//    @Query("Select f FROM food f Where LOWER(f.fName) like LOWER(CONCAT('%', :keyword, '%'))")
    public List<Food> findByFoodNameContainingIgnoreCase (String keyword);
}
