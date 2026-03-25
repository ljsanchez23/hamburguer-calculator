package com.hamburguer;

import com.hamburguer.application.usecase.AddConsumptionUseCase;
import com.hamburguer.application.usecase.CanEatHamburgerUseCase;
import com.hamburguer.application.usecase.ResetConsumptionUseCase;
import com.hamburguer.domain.port.ConsumptionRepository;
import com.hamburguer.infrastructure.cli.CliService;
import com.hamburguer.infrastructure.repository.FileConsumptionRepository;

public class Main {
    
    private static final int DAILY_LIMIT = 2600;
    private static final int HAMBURGER_CALORIES = 400;
    
    public static void main(String[] args) {
        ConsumptionRepository repository = new FileConsumptionRepository(DAILY_LIMIT);
        
        AddConsumptionUseCase addConsumptionUseCase = new AddConsumptionUseCase(repository);
        CanEatHamburgerUseCase canEatHamburgerUseCase = new CanEatHamburgerUseCase(repository, HAMBURGER_CALORIES);
        ResetConsumptionUseCase resetConsumptionUseCase = new ResetConsumptionUseCase(repository);
        
        CliService cliService = new CliService(
                addConsumptionUseCase,
                canEatHamburgerUseCase,
                resetConsumptionUseCase,
                DAILY_LIMIT,
                HAMBURGER_CALORIES
        );
        
        cliService.processCommand(args);
    }
}