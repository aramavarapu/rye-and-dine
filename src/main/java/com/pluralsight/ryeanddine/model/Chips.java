package com.pluralsight.ryeanddine.model;
import java.math.BigDecimal;
public class Chips implements Priceable {

    private static final BigDecimal CHIPS_PRICE = new BigDecimal("1.50");

    private String chipType;

    public Chips(String chipType) {
        this.chipType = chipType;
    }

    public String getChipType() {
        return chipType;
    }

    @Override
    public BigDecimal getPrice() {
        return CHIPS_PRICE;
    }
}
