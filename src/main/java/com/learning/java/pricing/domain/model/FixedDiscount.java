package com.learning.java.pricing.domain.model;

import java.math.BigDecimal;

public record FixedDiscount(BigDecimal amount) implements Discount {
}
