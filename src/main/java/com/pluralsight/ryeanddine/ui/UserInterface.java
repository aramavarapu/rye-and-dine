package com.pluralsight.ryeanddine.ui;
import com.pluralsight.ryeanddine.model.Order;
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
                case "2" -> addDrink();
                case "3" -> addChips();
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

    private void addDrink() {
        System.out.println("TODO: addDrink");
    }

    private void addChips() {
        System.out.println("TODO: addChips");
    }

    private void checkout() {
        System.out.println("TODO: checkout");
    }
}
