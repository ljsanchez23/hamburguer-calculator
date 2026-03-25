package com.hamburguer.domain.model;

public record DailyConsumption(int dailyLimit, int consumed, int remaining) {
    
    public DailyConsumption(int dailyLimit) {
        this(dailyLimit, 0, dailyLimit);
    }
    
    public DailyConsumption addConsumption(int kcal) {
        int newConsumed = consumed + kcal;
        int newRemaining = Math.max(0, dailyLimit - newConsumed);
        return new DailyConsumption(dailyLimit, newConsumed, newRemaining);
    }
    
    public boolean canEatHamburger(int hamburgerCalories) {
        return remaining >= hamburgerCalories;
    }
}