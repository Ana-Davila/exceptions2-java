package model.entities;

import model.exceptions.BusinessException;

public class Account {
    private Integer number;
    private String holder;
    private Double balance;
    private double withdrawLimit;

    public Account(Integer number, String holder, Double balance, double withdrawLimit) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public double getWithdrawLimit() {
        return withdrawLimit;
    }
    public  void deposit(Double amount){
        balance += amount;
    }
    public  void withdrow(double amount){
        if (amount > balance){
            throw new BusinessException("Insufficient funds");
        }
        if (amount > withdrawLimit){
            throw new BusinessException("The amount exceeds withdraw limit");
        }
        this.balance -= amount;
    }
}
