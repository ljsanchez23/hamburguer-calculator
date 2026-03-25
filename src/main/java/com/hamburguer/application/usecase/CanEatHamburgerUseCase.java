package com.hamburguer.application.usecase;

import com.hamburguer.domain.model.DailyConsumption;
import com.hamburguer.domain.port.ConsumptionRepository;

public class CanEatHamburgerUseCase {
    
    private final ConsumptionRepository repository;
    private final int hamburgerCalories;
    
    public CanEatHamburgerUseCase(ConsumptionRepository repository, int hamburgerCalories) {
        this.repository = repository;
        this.hamburgerCalories = hamburgerCalories;
    }
    
    public CanEatResult execute() {
        DailyConsumption current = repository.get();
        boolean canEat = current.canEatHamburger(hamburgerCalories);
        return new CanEatResult(canEat, current.remaining(), hamburgerCalories);
    }
    
    public record CanEatResult(boolean canEat, int remainingCalories, int hamburgerCalories) {}
}