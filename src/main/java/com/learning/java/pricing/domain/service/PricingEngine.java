package com.learning.java.pricing.domain.service;

import com.learning.java.pricing.domain.model.Discount;
import com.learning.java.pricing.domain.model.Product;

import java.math.BigDecimal;
import java.util.List;

public class PricingEngine {

    public PricingEngine(Product p, List<Discount> discounts) {
        this.p = p;

    }

    public BigDecimal amountAfterDiscount (Product p, List<Discount> discounts) {
        return 0;
    }
}
