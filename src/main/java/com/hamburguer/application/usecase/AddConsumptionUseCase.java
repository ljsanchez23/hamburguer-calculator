package com.hamburguer.application.usecase;

import com.hamburguer.domain.model.DailyConsumption;
import com.hamburguer.domain.port.ConsumptionRepository;

public class AddConsumptionUseCase {
    
    private final ConsumptionRepository repository;
    
    public AddConsumptionUseCase(ConsumptionRepository repository) {
        this.repository = repository;
    }
    
    public DailyConsumption execute(int kcal) {
        DailyConsumption current = repository.get();
        DailyConsumption updated = current.addConsumption(kcal);
        repository.save(updated);
        return updated;
    }
}