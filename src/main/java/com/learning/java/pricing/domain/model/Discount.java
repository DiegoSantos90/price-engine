package com.learning.java.pricing.domain.model;

public sealed interface Discount permits PercentageDiscount, FixedDiscount, BuyXGetYDiscount {
}
