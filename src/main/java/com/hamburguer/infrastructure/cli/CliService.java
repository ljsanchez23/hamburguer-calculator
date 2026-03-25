package com.hamburguer.infrastructure.cli;

import com.hamburguer.application.usecase.AddConsumptionUseCase;
import com.hamburguer.application.usecase.CanEatHamburgerUseCase;
import com.hamburguer.application.usecase.ResetConsumptionUseCase;
import com.hamburguer.domain.model.DailyConsumption;

public class CliService {
    
    private final AddConsumptionUseCase addConsumptionUseCase;
    private final CanEatHamburgerUseCase canEatHamburgerUseCase;
    private final ResetConsumptionUseCase resetConsumptionUseCase;
    private final int dailyLimit;
    private final int hamburgerCalories;
    
    public CliService(
            AddConsumptionUseCase addConsumptionUseCase,
            CanEatHamburgerUseCase canEatHamburgerUseCase,
            ResetConsumptionUseCase resetConsumptionUseCase,
            int dailyLimit,
            int hamburgerCalories) {
        this.addConsumptionUseCase = addConsumptionUseCase;
        this.canEatHamburgerUseCase = canEatHamburgerUseCase;
        this.resetConsumptionUseCase = resetConsumptionUseCase;
        this.dailyLimit = dailyLimit;
        this.hamburgerCalories = hamburgerCalories;
    }
    
    public void processCommand(String[] args) {
        if (args.length == 0) {
            printHelp();
            return;
        }
        
        String command = args[0];
        
        switch (command) {
            case "add" -> handleAdd(args);
            case "can-eat" -> handleCanEat();
            case "reset" -> handleReset();
            case "status" -> handleStatus();
            case "help" -> printHelp();
            default -> System.out.println("Unknown command: " + command + ". Use 'help' for available commands.");
        }
    }
    
    private void handleAdd(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: add <kcal>");
            return;
        }
        
        try {
            int kcal = Integer.parseInt(args[1]);
            DailyConsumption result = addConsumptionUseCase.execute(kcal);
            System.out.println("Added " + kcal + " kcal. Consumed: " + result.consumed() + ", Remaining: " + result.remaining());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number: " + args[1]);
        }
    }
    
    private void handleCanEat() {
        var result = canEatHamburgerUseCase.execute();
        if (result.canEat()) {
            System.out.println("YES! You can eat the hamburger (" + result.hamburgerCalories() + " kcal). You have " + result.remainingCalories() + " kcal remaining.");
        } else {
            System.out.println("NO. Not enough calories. Hamburger needs " + result.hamburgerCalories() + " kcal, but you only have " + result.remainingCalories() + " kcal remaining.");
        }
    }
    
    private void handleReset() {
        resetConsumptionUseCase.execute();
        System.out.println("Consumption reset. Daily limit: " + dailyLimit + " kcal");
    }
    
    private void handleStatus() {
        var result = canEatHamburgerUseCase.execute();
        int consumed = dailyLimit - result.remainingCalories();
        System.out.println("Daily limit: " + dailyLimit + " kcal");
        System.out.println("Consumed: " + consumed + " kcal");
        System.out.println("Remaining: " + result.remainingCalories() + " kcal");
    }
    
    private void printHelp() {
        System.out.println("Hamburguer Calculator");
        System.out.println("=====================");
        System.out.println("Commands:");
        System.out.println("  add <kcal>      - Add calories consumed");
        System.out.println("  can-eat         - Check if you can eat a hamburger (" + hamburgerCalories + " kcal)");
        System.out.println("  reset           - Reset daily consumption");
        System.out.println("  status          - Show current status");
        System.out.println("  help            - Show this help");
    }
}