package com.pluralsight.ryeanddine.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
public class Order {

    private ArrayList<Priceable> items = new ArrayList<>();
    private LocalDateTime dateTime;

    public Order() {
        this.dateTime = LocalDateTime.now();
    }

    public ArrayList<Priceable> getItems() {
        return items;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void add(Priceable item) {
        items.add(item);
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (Priceable item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }

    public boolean isValid() {
        return !items.isEmpty();
    }
}
