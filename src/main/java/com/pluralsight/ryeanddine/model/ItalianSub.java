package com.pluralsight.ryeanddine.model;

public class ItalianSub extends Sandwich {

    public ItalianSub() {
        super("White", 12, false);

        addTopping(new PremiumTopping("Salami", "meat"));
        addTopping(new PremiumTopping("Ham", "meat"));
        addTopping(new PremiumTopping("Provolone", "cheese"));
        addTopping(new RegularTopping("Lettuce"));
        addTopping(new RegularTopping("Tomatoes"));
        addTopping(new RegularTopping("Onions"));
        addTopping(new RegularTopping("Peppers"));
        addSauce("Italian");
    }

    @Override
    public String getName() {
        return "Italian Sub";
    }
}
