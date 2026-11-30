package com.pluralsight.ryeanddine.model;
import java.math.BigDecimal;
public class RegularTopping extends Topping {

    public RegularTopping(String name) {
        super(name, false);
    }

    @Override
    public BigDecimal getPrice(int size) {
        return BigDecimal.ZERO;
    }
}
