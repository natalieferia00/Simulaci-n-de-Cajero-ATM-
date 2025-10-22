import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ATM atm = new ATM();
        boolean authenticated = false;

        System.out.println("=========================================");
        System.out.println(" SIMULADOR DE CAJERO AUTOMÁTICO (ATM) ");
        System.out.println("=========================================");

        // --- 1. AUTENTICACIÓN (Bucle inicial) ---
        while (!authenticated) {
            System.out.println("\n--- INICIO DE SESIÓN ---");
            System.out.print("Introduce Número de Cuenta (ej. 123456): ");
            String accNumber = scanner.nextLine();

            try {
                System.out.print("Introduce PIN (ej. 1234): ");
                int pin = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                authenticated = atm.authenticate(accNumber, pin);

            } catch (InputMismatchException e) {
                System.out.println(" Entrada de PIN inválida. Por favor, ingresa solo números.");
                scanner.nextLine(); // Limpiar buffer
            }
        }

        // --- 2. SERVICIOS DEL CAJERO (Bucle Principal) ---
        while (authenticated) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Retiro de Efectivo");
            System.out.println("3. Depósito");
            System.out.println("4. Salir / Cerrar Sesión");
            System.out.print("Elige una opción: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                switch (choice) {
                    case 1:
                        displayBalance(atm);
                        break;
                    case 2:
                        handleTransaction(scanner, atm, "withdraw");
                        break;
                    case 3:
                        handleTransaction(scanner, atm, "deposit");
                        break;
                    case 4:
                        authenticated = false;
                        System.out.println("\n Gracias por usar el ATM. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción no válida. Inténtalo de nuevo.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número de opción.");
                scanner.nextLine(); // Limpiar buffer
            }
        }
        scanner.close();
    }

    // --- Métodos de Interfaz y Transacción ---

    private static void displayBalance(ATM atm) {
        System.out.println("\nSALDO ACTUAL:");
        System.out.printf("   Su saldo es: $%.2f\n", atm.checkBalance());
    }

    private static void handleTransaction(Scanner scanner, ATM atm, String type) {
        String action = type.equals("withdraw") ? "retirar" : "depositar";
        System.out.print("\nIntroduce la cantidad a " + action + ": $");

        try {
            double amount = scanner.nextDouble();
            scanner.nextLine(); // Limpiar buffer

            if (amount <= 0) {
                System.out.println("La cantidad debe ser positiva.");
                return;
            }

            if (type.equals("withdraw")) {
                atm.performWithdrawal(amount);
            } else {
                atm.performDeposit(amount);
            }

        } catch (InputMismatchException e) {
            System.out.println("Cantidad inválida. Por favor, ingresa un valor numérico.");
            scanner.nextLine(); // Limpiar buffer
        }
    }
}
