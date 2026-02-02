package model;

public interface MoneyAcceptor {

    int getBalance();
    void addMoney(int amount);
    void withdraw(int amount);

}
