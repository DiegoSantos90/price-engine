package com.learning.java.pricing.domain.model;

public record BuyXGetYDiscount(Integer buyQuantity, Integer freeQuantity) implements Discount {
}
