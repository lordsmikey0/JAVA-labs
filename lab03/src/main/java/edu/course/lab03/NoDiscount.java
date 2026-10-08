package edu.course.lab03;

public class NoDiscount implements DiscountPolicy {
    @Override
    public double apply(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("[ERROR] price must be a positive value");
        }
        return price;
    }
}
