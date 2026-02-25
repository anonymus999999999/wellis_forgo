package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Investment {

    @Id
    @GeneratedValue
    private Long investmentId;

    @Column(nullable = false)
    private String investmentType;

    @Column(nullable = false)
    private double amount;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Portfolio portfolio;

    protected Investment() {}

    public Investment(String investmentType, double amount, Portfolio portfolio) {
        this.investmentType = investmentType;
        this.amount = amount;
        this.portfolio = portfolio;
    }

    public Long getInvestmentId() {
        return investmentId;
    }

    public String getInvestmentType() {
        return investmentType;
    }

    public void setInvestmentType(String investmentType) {
        this.investmentType = investmentType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(Portfolio portfolio) {
        this.portfolio = portfolio;
    }
}