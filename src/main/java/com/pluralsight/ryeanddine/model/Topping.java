package com.pluralsight.ryeanddine.model;
import java.math.BigDecimal;
public abstract class Topping {

    private String name;
    private boolean premium;

    public Topping(String name, boolean premium) {
        this.name = name;
        this.premium = premium;
    }

    public String getName() {
        return name;
    }

    public boolean isPremium() {
        return premium;
    }

    public abstract BigDecimal getPrice(int size);

    @Override
    public String toString() {
        return name;
    }
}
