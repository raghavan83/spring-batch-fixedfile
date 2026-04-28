package com.example.spring_batch_fixedfile.reader;

import java.sql.Date;

import javax.sql.DataSource;

import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.example.spring_batch_fixedfile.model.Settlement;

@Component
@StepScope
public class SettlementReader extends JdbcCursorItemReader<Settlement> {

    public SettlementReader(DataSource dataSource,
                            @Value("#{jobParameters['settlementDate']}") String settlementDate,
                            @Value("#{jobParameters['recordType']}") String recordType) {
        setDataSource(dataSource);
        setSql("SELECT id, settlement_date, account_number, amount, currency, status " +
               "FROM settlements WHERE settlement_date = ? AND status = ?");
        setPreparedStatementSetter(ps -> {
            ps.setDate(1, Date.valueOf(settlementDate));
            ps.setString(2, recordType);
        });
        setRowMapper((rs, rowNum) -> new Settlement(
                rs.getLong("id"),
                rs.getDate("settlement_date").toLocalDate(),
                rs.getString("account_number"),
                rs.getBigDecimal("amount"),
                rs.getString("currency"),
                rs.getString("status")
        ));
    }
}

