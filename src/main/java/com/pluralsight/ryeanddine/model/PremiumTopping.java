package com.pluralsight.ryeanddine.model;
import java.math.BigDecimal;
public class PremiumTopping extends Topping {

    private static final BigDecimal MEAT_4 = new BigDecimal("1.00");
    private static final BigDecimal MEAT_8 = new BigDecimal("2.00");
    private static final BigDecimal MEAT_12 = new BigDecimal("3.00");

    private static final BigDecimal EXTRA_MEAT_4 = new BigDecimal("0.50");
    private static final BigDecimal EXTRA_MEAT_8 = new BigDecimal("1.00");
    private static final BigDecimal EXTRA_MEAT_12 = new BigDecimal("1.50");

    private static final BigDecimal CHEESE_4 = new BigDecimal("0.75");
    private static final BigDecimal CHEESE_8 = new BigDecimal("1.50");
    private static final BigDecimal CHEESE_12 = new BigDecimal("2.25");

    private static final BigDecimal EXTRA_CHEESE_4 = new BigDecimal("0.30");
    private static final BigDecimal EXTRA_CHEESE_8 = new BigDecimal("0.60");
    private static final BigDecimal EXTRA_CHEESE_12 = new BigDecimal("0.90");

    private String type;
    private boolean extra;

    public PremiumTopping(String name, String type) {
        super(name, true);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    @Override
    public BigDecimal getPrice(int size) {
        BigDecimal price = getBasePrice(size);

        if (extra) {
            price = price.add(getExtraPrice(size));
        }
        return price;
    }

    private BigDecimal getBasePrice(int size) {
        if (type.equals("meat")) {
            switch (size) {
                case 4:
                    return MEAT_4;
                case 8:
                    return MEAT_8;
                case 12:
                    return MEAT_12;
            }
        } else if (type.equals("cheese")) {
            switch (size) {
                case 4:
                    return CHEESE_4;
                case 8:
                    return CHEESE_8;
                case 12:
                    return CHEESE_12;
            }
        }
        throw new IllegalStateException("Unknown topping type or size");
    }

    private BigDecimal getExtraPrice(int size) {
        if (type.equals("meat")) {
            switch (size) {
                case 4:
                    return EXTRA_MEAT_4;
                case 8:
                    return EXTRA_MEAT_8;
                case 12:
                    return EXTRA_MEAT_12;
            }
        } else if (type.equals("cheese")) {
            switch (size) {
                case 4:
                    return EXTRA_CHEESE_4;
                case 8:
                    return EXTRA_CHEESE_8;
                case 12:
                    return EXTRA_CHEESE_12;
            }
        }
        throw new IllegalStateException("Unknown topping type or size");
    }
}
