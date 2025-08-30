package src.atm;


import java.text.DecimalFormat;
import java.util.Scanner;

public class Account {

    private int customerNumber;
    private int pinNumber;
    private double checkingBalance = 0;
    private double savingBalance = 0;

    Scanner input = new Scanner(System.in);
    DecimalFormat money = new DecimalFormat("'$'###,##0.00");
    

    public int getCustomerNumber() {
        return customerNumber;
    }
    public int getPinNumber() {
        return pinNumber;
    }

    public int setCustomerNumber(int customerNumber) {
        this.customerNumber = customerNumber;
        return this.customerNumber;
    }

    public int setPinNumber(int pinNumber) {
        this.pinNumber = pinNumber;
        return this.pinNumber;
    }

    public double setCheckingBalance(double checkingBalance) {
        this.checkingBalance = checkingBalance;
        return this.checkingBalance;
    }

    public double setSavingBalance(double savingBalance) {
        this.savingBalance = savingBalance;
        return this.savingBalance;
    }

    public double getCheckingBalance() {
        return checkingBalance;
    }

    public double getSavingBalance() {
        return savingBalance;
    }

    public double calcCheckingWithdraw(double amount) {
        checkingBalance = (checkingBalance - amount);
        return checkingBalance;
    }

    public double calcSavingWithdraw(double amount) {
        savingBalance = (savingBalance - amount);
        return savingBalance;
    }

    public double calcCheckingDeposit(double amount) {
        checkingBalance = (checkingBalance + amount);
        return checkingBalance;
    }

    public double calcSavingDeposit(double amount) {
        savingBalance = (savingBalance + amount);
        return savingBalance;
    }

    // Withdraw from Checking
    public void getCheckingWithdrawInput() {
        System.out.println("Checking Account Balance: " + money.format(getCheckingBalance()));
        System.out.print("Enter amount to withdraw from Checking Account: ");
        double amount = input.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > getCheckingBalance()) {
            System.out.println("Insufficient funds");
        } else {
            calcCheckingWithdraw(amount);
            System.out.println("New Checking Account Balance: " + money.format(getCheckingBalance()));
        }
    }

    // Withdraw from Saving
    public void getSavingWithdrawInput() {
        System.out.println("Saving Account Balance: " + money.format(getSavingBalance()));
        System.out.print("Enter amount to withdraw from Saving Account: ");
        double amount = input.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > getSavingBalance()) {
            System.out.println("Insufficient funds");
        } else {
            calcSavingWithdraw(amount);
            System.out.println("New Saving Account Balance: " + money.format(getSavingBalance()));
        }
    }

    // Deposit into Saving
    public void getSavingDepositInput() {
        System.out.println("Saving Account Balance: " + money.format(getSavingBalance()));
        System.out.print("Enter amount to deposit into Saving Account: ");
        double amount = input.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            calcSavingDeposit(amount);
            System.out.println("New Saving Account Balance: " + money.format(getSavingBalance()));
        }
    }

    // Deposit into Checking (FIXED)
    public void getCheckingDepositInput() {
        System.out.println("Checking Account Balance: " + money.format(getCheckingBalance()));
        System.out.print("Enter amount to deposit into Checking Account: ");
        double amount = input.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            calcCheckingDeposit(amount);
            System.out.println("New Checking Account Balance: " + money.format(getCheckingBalance()));
        }
    }
}
