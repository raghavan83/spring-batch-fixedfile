package com.example.spring_batch_fixedfile.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Settlement {

    private Long id;
    private LocalDate settlementDate;
    private String accountNumber;
    private BigDecimal amount;
    private String currency;
    private String status;

    // Constructors
    public Settlement() {}

    public Settlement(Long id, LocalDate settlementDate, String accountNumber,
                      BigDecimal amount, String currency, String status) {
        this.id = id;
        this.settlementDate = settlementDate;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getSettlementDate() { return settlementDate; }
    public void setSettlementDate(LocalDate settlementDate) { this.settlementDate = settlementDate; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // toString for logging/debugging
    @Override
    public String toString() {
        return "Settlement{" +
                "id=" + id +
                ", settlementDate=" + settlementDate +
                ", accountNumber='" + accountNumber + '\'' +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

