/**
 * Clase ATM: Modela la lógica del cajero automático.
 */
public class ATM {
    // Simulación de una base de datos con una cuenta predefinida
    private Account activeAccount;

    // Constructor - inicializa con una cuenta de ejemplo
    public ATM() {
        // Cuenta de ejemplo: Número 123456, PIN 1234, Saldo inicial 500.00
        this.activeAccount = new Account("123456", 1234, 500.00);
    }

    // --- Lógica de Autenticación ---

    /**
     * Autentica al usuario. En un sistema real, buscaría la cuenta.
     * Aquí, solo validamos el PIN contra la cuenta activa de ejemplo.
     */
    public boolean authenticate(String accNumber, int pin) {
        // En esta simulación simple, solo validamos si el número y el PIN coinciden con la cuenta de ejemplo
        if (activeAccount.getAccountNumber().equals(accNumber) && activeAccount.validatePin(pin)) {
            System.out.println("Autenticación exitosa. Bienvenido.");
            return true;
        }
        System.out.println("Número de cuenta o PIN incorrecto. Inténtalo de nuevo.");
        return false;
    }

    // --- Servicios del Cajero (Delegate Methods) ---

    public double checkBalance() {
        return activeAccount.getBalance();
    }

    public boolean performDeposit(double amount) {
        if (activeAccount.deposit(amount)) {
            System.out.printf("Depósito exitoso. Cantidad: $%.2f\n", amount);
            return true;
        }
        System.out.println("Error: La cantidad a depositar debe ser positiva.");
        return false;
    }

    public boolean performWithdrawal(double amount) {
        if (amount > activeAccount.getBalance()) {
            System.out.println(" ERROR: Saldo insuficiente.");
            return false;
        }
        if (activeAccount.withdraw(amount)) {
            System.out.printf(" Retiro exitoso. Cantidad: $%.2f\n", amount);
            return true;
        }
        System.out.println("Error: La cantidad a retirar debe ser positiva.");
        return false;
    }
}