package com.example.spring_batch_fixedfile.processor;

import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import com.example.spring_batch_fixedfile.model.Settlement;

@Component
@StepScope
public class SettlementProcessor implements ItemProcessor<Settlement, Settlement> {
    @Override
    public Settlement process(Settlement item) {
        // Example: uppercase currency
        item.setCurrency(item.getCurrency().toUpperCase());
        return item;
    }
}

