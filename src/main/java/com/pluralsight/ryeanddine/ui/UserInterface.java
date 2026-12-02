package com.pluralsight.ryeanddine.ui;
import com.pluralsight.ryeanddine.data.ReceiptWriter;
import com.pluralsight.ryeanddine.model.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class UserInterface {

    private static final List<String> MEATS = List.of("Steak", "Ham", "Salami", "Roast Beef", "Chicken", "Bacon");
    private static final List<String> CHEESES = List.of("American", "Provolone", "Cheddar", "Swiss");
    private static final List <String> REGULAR_TOPPINGS = List.of("Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapeños", "Cucumbers", "Pickles", "Guacamole", "Mushrooms");
    private static final List<String> SAUCES = List.of("Mayo", "Mustard", "Ketchup", "Italian", "Thousand Island", "Vinaigrette");
    private static final List<String> SIDES = List.of("Au Jus", "Sauce");

    private Scanner scanner = new Scanner(System.in);

    public void runHomeScreen() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("=== Rye and Dine ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> runOrderScreen();
                case "0" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("That is not an option. Enter 1 or 0.");
            }
        }
    }

    private void runOrderScreen() {
        Order order = new Order();
        boolean ordering = true;

        while (ordering) {
            displayOrder(order);
            System.out.println();
            System.out.println("--- Your Order ---");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addSandwich(order);
                case "2" -> addDrink(order);
                case "3" -> addChips(order);
                case "4" -> {
                    if (checkout(order)) {
                        ordering = false;
                    }
                }
                case "0" -> {
                    System.out.println("Order Canceled");
                    ordering = false;
                }
                default -> System.out.println("That is not an option.");
            }
        }
    }

    private void addSandwich(Order order) {
        String bread = chooseBread();
        int size = chooseSize();

        Sandwich sandwich = new Sandwich(bread, size, false);

        addPremiumToppings(sandwich, "meat", MEATS);
        addPremiumToppings(sandwich, "cheese", CHEESES);

        for (String name : chooseMany("topping", REGULAR_TOPPINGS)) {
            sandwich.addTopping(new RegularTopping(name));
        }

        for (String name : chooseMany("sauce", SAUCES)) {
            sandwich.addSauce(name);
        }

        for (String name: chooseMany("side", SIDES)) {
            sandwich.addSide(name);
        }

        sandwich.setToasted(askYesNo("Would you like the sandwich toasted?"));

        order.add(sandwich);
    }

    private void addDrink(Order order) {
        System.out.println("--- Add Drink ---");

        System.out.print("Choose a size (Small, Medium, or Large): ");
        String size = scanner.nextLine().trim();

        while (!size.equalsIgnoreCase("Small") && !size.equalsIgnoreCase("Medium") && !size.equalsIgnoreCase("Large")) {

            System.out.println("Invalid size. Please enter Small, Medium, or Large.");
            System.out.print("Choose a size: ");
            size = scanner.nextLine().trim();
        }

        String flavor = askForText("Choose a flavor: ");

        Drink drink = new Drink(size, flavor);

        order.add(drink);

        System.out.println(size + " " + flavor + " added to your order!");
    }

    private void addChips(Order order) {
        System.out.println("--- Add Chips ---");

        String chipType = askForText("Choose your chip type: ");

        Chips chips = new Chips(chipType);

        order.add(chips);

        System.out.println(chipType + " chips added to your order!");
    }

    private void displayOrder(Order order) {
        System.out.println("--- Order So Far ---");


        if (!order.isValid()) {
            System.out.println("No items added yet.");
            return;
        }

        for (Priceable item : order.getItems()) {
            System.out.println(item.getClass().getSimpleName() + " - $" + item.getPrice().toPlainString());
        }

    }

    private boolean checkout(Order order) {

        if (!order.isValid()) {
            System.out.println("Your order is empty. Add a sandwich, drink, or chips before checking out.");
            return false;
        }
        System.out.println();
        System.out.println("=== Checkout ===");
        System.out.print(builderOrderText(order));

        while (true) {
            System.out.println();
            System.out.println("1) Confirm");
            System.out.println("0) Cancel");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    try {
                        ReceiptWriter receiptWriter = new ReceiptWriter();
                        receiptWriter.saveReceipt(builderOrderText(order));

                        System.out.println("Thank you for the order!");
                        return true;
                    } catch (IOException e) {
                        System.out.println("Could not save receipt.");
                        return false;
                    }
                }
                case "0" -> {
                    System.out.println("Order Canceled");
                    return true;
                }
                default -> System.out.println("That is not an option.");
            }
        }
    }

    private String builderOrderText(Order order) {
        StringBuilder text = new StringBuilder();

        for (Priceable item: order.getItems()) {
            if (item instanceof Sandwich sandwich) {
                text.append(describeSandwich(sandwich));
            } else if (item instanceof Drink drink) {
                text.append(String.format("%-40s $%.2f%n", "Drink: " + drink.getFlavor() + ", " + drink.getSize(), drink.getPrice()));
            } else if (item instanceof Chips chips) {
                text.append(String.format("%-40s $%.2f%n", "Chips: " + chips.getChipType(), chips.getPrice()));
            }
        }

        text.append(String.format("%n%-40s $%.2f%n", "Total:", order.getTotal()));

        return text.toString();
    }

    private String describeSandwich(Sandwich sandwich) {
        StringBuilder text = new StringBuilder();

        String toasted = sandwich.isToasted() ? ", toasted" : "";
        text.append(String.format("%-40s $%.2f%n", "Sandwich: " + sandwich.getSize() + "\" " + sandwich.getBread() + toasted, sandwich.getPrice()));

        for (Topping topping : sandwich.getToppings()) {
            String extra = "";
            if (topping instanceof PremiumTopping premium && premium.isExtra()) {
                extra = " (extra)";
            }
            text.append(String.format("    %s%s%n", topping.getName(), extra));
        }

        if (!sandwich.getSauces().isEmpty()) {
            text.append(String.format("    Sauces: %s%n", String.join(", ", sandwich.getSauces())));
        }

        if (!sandwich.getSides().isEmpty()) {
            text.append(String.format("    Sides: %s%n", String.join(", ", sandwich.getSides())));
        }

        return text.toString();
    }


    private String chooseBread() {
        System.out.println("Choose your bread:");
        System.out.println("1) White");
        System.out.println("2) Wheat");
        System.out.println("3) Rye");
        System.out.println("4) Wrap");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                return "White";
            case "2":
                return "Wheat";
            case "3":
                return "Rye";
            case "4":
                return "Wrap";
            default:
                System.out.println("That is not an option.");
                return chooseBread();
        }
    }

    private int chooseSize() {
        System.out.println("Choose your sandwich size:");
        System.out.println("1) 4 inch");
        System.out.println("2) 8 inch");
        System.out.println("3) 12 inch");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                return 4;
            case "2":
                return 8;
            case "3":
                return 12;
            default:
                System.out.println("That is not an option.");
                return chooseSize();
        }
    }

    private void addPremiumToppings(Sandwich sandwich, String type, List<String> choices) {
        boolean adding = true;

        while (adding) {
            System.out.println();
            System.out.println("Add a " + type + " (0 when you're done):");
            for (int i = 0; i < choices.size(); i++) {
                System.out.println(" " + (i + 1) + ") " + choices.get(i));
            }
            System.out.print("Your choice: ");

            int number = readNumber(scanner.nextLine().trim());

            if (number == 0) {
                adding = false;
            } else if (number >= 1 && number <= choices.size()) {
                String name = choices.get(number - 1);

                PremiumTopping topping = new PremiumTopping(name, type);
                topping.setExtra(askYesNo("Extra " + name + "?"));
                sandwich.addTopping(topping);

                System.out.println(name + " added");
            } else {
                System.out.println("That is not an option.");
            }
        }
    }

    private List<String> chooseMany(String kind, List<String> choices) {

        List<String> chosen = new ArrayList<>();
        boolean adding = true;

        while (adding) {
            System.out.println();
            System.out.println("Add a " + kind + " (0 when you're done):");
            for (int i = 0; i < choices.size(); i++) {
                System.out.println(" " + (i + 1) + ") " + choices.get(i));
            }
            System.out.print("Your choice: ");

            int number = readNumber(scanner.nextLine().trim());

            if (number == 0) {
                adding = false;
            } else if (number >= 1 && number <= choices.size()) {
                String name = choices.get(number - 1);
                chosen.add(name);
                System.out.println(name + " added");
            } else {
                System.out.println("That is not an option");
            }
        }
        return chosen;
    }

    private int readNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private boolean askYesNo(String question) {
        while (true) {
            System.out.print(question + " (y/n): ");
            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("y")) {
                return true;
            }
            if (answer.equalsIgnoreCase("n")){
                return false;
            }
            System.out.println("Please enter y or n");
        }
    }

    private String askForText(String question) {
        while (true) {
            System.out.print(question);
            String answer = scanner.nextLine().trim();

            if (!answer.isEmpty()) {
                return answer;
            }
            System.out.println("Please enter something");
        }
    }
}
