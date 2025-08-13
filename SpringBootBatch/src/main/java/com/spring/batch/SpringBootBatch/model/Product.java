package com.spring.batch.SpringBootBatch.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private int productId;
    private String title;
    private String description;
    private int price;
    private int discount;
    private double discountedPrice;

}
