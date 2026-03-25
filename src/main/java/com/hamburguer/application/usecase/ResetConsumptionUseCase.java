package com.hamburguer.application.usecase;

import com.hamburguer.domain.port.ConsumptionRepository;

public class ResetConsumptionUseCase {
    
    private final ConsumptionRepository repository;
    
    public ResetConsumptionUseCase(ConsumptionRepository repository) {
        this.repository = repository;
    }
    
    public void execute() {
        repository.reset();
    }
}