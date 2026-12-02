package com.pluralsight.ryeanddine.model;

public class ChickenRanchWrap extends Sandwich {

    public ChickenRanchWrap() {
        super("Wrap", 8, false);

        addTopping(new PremiumTopping("Chicken", "meat"));
        addTopping(new PremiumTopping("Bacon", "meat"));
        addTopping(new PremiumTopping("Cheddar", "cheese"));
        addTopping(new RegularTopping("Lettuce"));
        addTopping(new RegularTopping("Tomatoes"));
        addSauce("Ranch");
    }

    @Override
    public String getName() {
        return "Chicken Ranch Wrap";
    }
}
