package com.pluralsight.ryeanddine.ui;
import com.pluralsight.ryeanddine.model.Order;
import com.pluralsight.ryeanddine.model.Drink;
import com.pluralsight.ryeanddine.model.Chips;
import com.pluralsight.ryeanddine.model.Priceable;
import java.util.Scanner;
public class UserInterface {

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
                default -> System.out.println("That is not a option. Enter 1 or 0.");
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
                case "1" -> addSandwich();
                case "2" -> addDrink(order);
                case "3" -> addChips(order);
                case "4" -> checkout();
                case "0" -> {
                    System.out.println("Order Canceled");
                    ordering = false;
                }
                default -> System.out.println("That is not a option.");
            }
        }
    }

    private void addSandwich() {
        System.out.println("TODO: addSandwich");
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

        System.out.print("Choose a flavor: ");
        String flavor = scanner.nextLine().trim();

        Drink drink = new Drink(size, flavor);

        order.add(drink);

        System.out.println(size + " " + flavor + " added to your order!");
    }

    private void addChips(Order order) {
        System.out.println("--- Add Chips ---");

        System.out.print("Choose your chip type: ");
        String chipType = scanner.nextLine().trim();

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

    private void checkout() {
        System.out.println("TODO: checkout");
    }
}
