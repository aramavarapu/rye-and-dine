package com.pluralsight.ryeanddine.model;
import java.math.BigDecimal;
public class Drink implements Priceable {

    private static final BigDecimal SMALL_PRICE = new BigDecimal("2.00");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("2.50");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("3.00");

    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public  BigDecimal getPrice() {
        switch (size.toLowerCase()) {
            case "Small":
                return SMALL_PRICE;
            case "Medium":
                return MEDIUM_PRICE;
            case "Large":
                return LARGE_PRICE;
            default:
                throw new IllegalStateException("Unknown drink size: " + size);
        }
    }
}
