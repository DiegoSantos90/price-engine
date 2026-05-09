package com.learning.java.pricing.domain.model;

import java.math.BigDecimal;

public record PercentageDiscount(BigDecimal rate) implements Discount {
}
