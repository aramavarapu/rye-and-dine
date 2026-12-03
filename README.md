# Rye and Dine
An app for a custom sandwich shop. A customer builds an order one item at a time, checks the details and total, and confirms it. Every confirmed order is saved as its own receipt file.

## Features
- Home screen with New Order and Exit. The app keeps running until you choose Exit.
- Build an order with any number of sandwiches, drinks, and chips. The most recent item is always shown last.
- Build your own sandwich: choose the bread (white, wheat, rye, or wrap) and the size (4", 8", or 12"), then add meats, cheeses, other toppings, sauces, and sides, and choose whether it is toasted.
- Meats and cheeses ask "Extra?" for each one, and the extra costs more. Other toppings, sauces, and sides are included.
- Signature sandwiches to start from: BLT, Philly Cheese Steak, Italian Sub, French Dip, Chicken Ranch Wrap, Veggie Delight, and Rye Reuben. You can remove or add toppings on any of them.
- Drinks in small, medium, and large, and chips.
- Checkout shows every item with its toppings and price, then the order total, so the customer can check the order before confirming.
- Confirm saves the receipt and goes back to Home. Cancel throws the order away and goes back to Home.
- Each receipt is saved in the receipts folder in its own file, named by the date and time of the order.
- An empty order cannot check out. The app shows a message and returns to the Order screen.
- A letter, a blank, or a number that is not on the list asks again, so the app does not crash.

## How to run it
1. Clone the repository and open it in IntelliJ
2. Run Main.java
3. Type a number from the menu, like 1 for a new order, and press Enter
4. After you confirm an order, look for the receipt in the receipts folder in the project folder

## Interesting code
An order can hold sandwiches, drinks, and chips, and they are all priced differently. Order does not need to know which kind each item is. Every item implements Priceable, so the total is just a loop that asks each item for its price and adds them up. Each class works out its own price. A sandwich adds the bread price for its size to the price of each topping, a drink looks up its size, and chips always cost the same.
```java
public BigDecimal getTotal() {
    BigDecimal total = BigDecimal.ZERO;

    for (Priceable item : items) {
        total = total.add(item.getPrice());
    }
    return total;
}
```
## Screenshots
![HomeScreen.png](images/HomeScreen.png)
![OrderScreen.png](images/OrderScreen.png)

## Class Diagram
![rye-and-dine-diagram.png](rye-and-dine-diagram.png)