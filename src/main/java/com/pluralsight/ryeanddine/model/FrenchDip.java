package com.pluralsight.ryeanddine.model;

public class FrenchDip extends Sandwich {

    public FrenchDip() {
        super("White", 8, true);

        addTopping(new PremiumTopping("Roast Beef", "meat"));
        addTopping(new PremiumTopping("Swiss", "cheese"));
        addTopping(new RegularTopping("Onions"));
        addSide("Au Jus");
    }

    @Override
    public String getName() {
        return "French Dip";
    }
}
