package com.pluralsight.ryeanddine.model;

public class PhillyCheeseSteak extends Sandwich {

    public PhillyCheeseSteak() {
        super("White", 8, true);

        addTopping(new PremiumTopping("Steak", "meat"));
        addTopping(new PremiumTopping("American", "cheese"));
        addTopping(new RegularTopping("Peppers"));
        addSauce("Mayo");
    }

    @Override
    public String getName() {
        return "Philly Cheese Steak";
    }
}
