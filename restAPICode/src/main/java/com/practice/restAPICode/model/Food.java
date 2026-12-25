package com.practice.restAPICode.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Food {
    @Id
    private Integer fId;
    private String foodName;
    private int fPrice;
    private int fQuantity;
    private String fDescription;
}
