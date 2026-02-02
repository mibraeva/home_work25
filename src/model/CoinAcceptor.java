package model;

public class CoinAcceptor implements MoneyAcceptor{
    private int amount;

    public CoinAcceptor(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public int getBalance() {
        return amount;
    }

    @Override
    public void addMoney(int money) {
        this.amount += money;

    }

    @Override
    public void withdraw(int money) {
        this.amount -= money;

    }
}
