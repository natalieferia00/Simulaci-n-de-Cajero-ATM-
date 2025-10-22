/**
 * Clase Account: Modela una cuenta bancaria con saldo y PIN.
 * Implementa la encapsulación.
 */
public class Account {
    private String accountNumber;
    private int pin;
    private double balance;

    // Constructor
    public Account(String accountNumber, int pin, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = initialDeposit;
    }

    // --- Getters ---
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // --- Lógica de Transacciones ---

    /**
     * Verifica si el PIN ingresado es correcto.
     */
    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    /**
     * Intenta depositar una cantidad.
     */
    public boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            return true;
        }
        return false;
    }

    /**
     * Intenta retirar una cantidad.
     */
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            this.balance -= amount;
            return true;
        }
        return false;
    }
}