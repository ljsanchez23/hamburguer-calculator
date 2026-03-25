package com.hamburguer.domain.port;

import com.hamburguer.domain.model.DailyConsumption;

public interface ConsumptionRepository {
    void save(DailyConsumption consumption);
    DailyConsumption get();
    void reset();
}