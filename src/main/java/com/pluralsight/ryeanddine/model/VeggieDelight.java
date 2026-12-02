package com.pluralsight.ryeanddine.model;

public class VeggieDelight extends Sandwich {

    public VeggieDelight() {
        super("Wheat", 8, false);

        addTopping(new PremiumTopping("Provolone", "cheese"));
        addTopping(new RegularTopping("Lettuce"));
        addTopping(new RegularTopping("Tomatoes"));
        addTopping(new RegularTopping("Cucumbers"));
        addTopping(new RegularTopping("Peppers"));
        addTopping(new RegularTopping("Onions"));
        addTopping(new RegularTopping("Mushrooms"));
        addSauce("Vinaigrette");
    }

    @Override
    public String getName() {
        return "Veggie Delight";
    }
}
