package edu.course.lab03;

public class PercentDiscount implements DiscountPolicy {
    public final double percent;

    public PercentDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("[ERROR] percent should be from 0 to 100");
        }

        this.percent = percent;
    }

    @Override
    public double apply(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("[ERROR] price must be a positive value");
        }

        return price * (1 - percent / 100);
    }
}
