package com.spring.batch.SpringBootBatch.config;

import com.spring.batch.SpringBootBatch.model.Product;
import org.springframework.batch.item.ItemProcessor;

public class CustomItemProcessor implements ItemProcessor<Product, Product> {
    @Override
    public Product process(Product item) throws Exception {

        //transform logic
        int discountPer = item.getDiscount();
        int originalPrice = item.getPrice();
        double discount = ((double) discountPer / 100) * originalPrice;
        double finalPrice = originalPrice - discount;
        item.setDiscountedPrice(finalPrice);

        return item;
    }
}
