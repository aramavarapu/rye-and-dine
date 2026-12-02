package com.pluralsight.ryeanddine.model;

public class BLT extends Sandwich {
    public BLT() {
        super("White", 8, true);

        addTopping(new PremiumTopping("Bacon", "meat"));
        addTopping(new PremiumTopping("Cheddar", "cheese"));
        addTopping(new RegularTopping("Lettuce"));
        addTopping(new RegularTopping("Tomatoes"));
        addSauce("Ranch");
    }

    @Override
    public String getName() {
        return "BLT";
    }
}
