package com.practice.restAPICode.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Food {
    private int fId;
    private String fName;
    private int fPrice;
    private int fQuantity;
    private String fDescription;
}
