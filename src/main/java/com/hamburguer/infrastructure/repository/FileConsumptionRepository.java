package com.hamburguer.infrastructure.repository;

import com.hamburguer.domain.model.DailyConsumption;
import com.hamburguer.domain.port.ConsumptionRepository;
import java.io.*;

public class FileConsumptionRepository implements ConsumptionRepository {
    
    private static final String FILE_PATH = "consumption.txt";
    private final int dailyLimit;
    
    public FileConsumptionRepository(int dailyLimit) {
        this.dailyLimit = dailyLimit;
    }
    
    @Override
    public void save(DailyConsumption consumption) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            writer.println(consumption.dailyLimit());
            writer.println(consumption.consumed());
            writer.println(consumption.remaining());
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }
    
    @Override
    public DailyConsumption get() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new DailyConsumption(dailyLimit);
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            int limit = Integer.parseInt(reader.readLine().trim());
            int consumed = Integer.parseInt(reader.readLine().trim());
            int remaining = Integer.parseInt(reader.readLine().trim());
            return new DailyConsumption(limit, consumed, remaining);
        } catch (Exception e) {
            return new DailyConsumption(dailyLimit);
        }
    }
    
    @Override
    public void reset() {
        save(new DailyConsumption(dailyLimit));
    }
}