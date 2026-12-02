package com.pluralsight.ryeanddine.model;

public class RyeReuben extends Sandwich {

    public RyeReuben() {
        super("Rye", 8, true);

        addTopping(new PremiumTopping("Roast Beef", "meat"));
        addTopping(new PremiumTopping("Swiss", "cheese"));
        addTopping(new RegularTopping("Pickles"));
        addTopping(new RegularTopping("Onions"));
        addSauce("Thousand Island");
    }

    @Override
    public String getName() {
        return "Rye Reuben";
    }

}
