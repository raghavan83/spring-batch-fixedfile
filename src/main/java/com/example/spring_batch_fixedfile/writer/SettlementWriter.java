package com.example.spring_batch_fixedfile.writer;

import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;

import com.example.spring_batch_fixedfile.model.Settlement;

@Component
@StepScope
public class SettlementWriter extends FlatFileItemWriter<Settlement> {

    public SettlementWriter(@Value("#{jobParameters['outputFileName']}") String outputFileName) {
        setResource(new FileSystemResource(outputFileName));
        setLineAggregator(item -> String.format("%-20s%015.2f%-3s%-10s",
                item.getAccountNumber(),
                item.getAmount(),
                item.getCurrency(),
                item.getStatus()));
    }
}

