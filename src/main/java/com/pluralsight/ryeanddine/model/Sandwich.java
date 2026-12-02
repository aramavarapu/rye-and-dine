package com.pluralsight.ryeanddine.model;
import java.math.BigDecimal;
import java.util.ArrayList;
public class Sandwich implements Priceable {

    private static final BigDecimal FOUR_INCH = new BigDecimal("5.50");
    private static final BigDecimal EIGHT_INCH = new BigDecimal("7.00");
    private static final BigDecimal TWELVE_INCH = new BigDecimal("8.50");

    private String bread;
    private int size;
    private boolean toasted;
    private ArrayList<Topping> toppings = new ArrayList<>();
    private ArrayList<String> sauces = new ArrayList<>();
    private ArrayList<String> sides = new ArrayList<>();

    public Sandwich(String bread, int size, boolean toasted) {
        this.bread = bread;
        this.size = size;
        this.toasted = toasted;
    }

    public String getBread() {
        return bread;
    }

    public String getName() {
        return "Sandwich";
    }

    public int getSize() {
        return size;
    }

    public boolean isToasted() {
        return toasted;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public ArrayList<String> getSauces() {
        return sauces;
    }

    public ArrayList<String> getSides() {
        return sides;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void addSide(String side) {
        sides.add(side);
    }

    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = getBasePrice();

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }
        return total;
    }

    private BigDecimal getBasePrice() {
        switch (size) {
            case 4:
                return FOUR_INCH;
            case 8:
                return EIGHT_INCH;
            case 12:
                return TWELVE_INCH;
            default:
                throw new IllegalStateException("Unknown sandwich size");
        }
    }
}
