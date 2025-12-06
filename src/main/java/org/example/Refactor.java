package org.example;

import java.util.Scanner;

public class Refactor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;
        do {
            print("Elige una opción:");
            print("1. Sumatorio");
            print("2. Media");
            print("3. Salir");
            option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                int num = getNum(scanner);
                int sum = getSum(num);
                print("El sumatorio es " + sum);

            } else if (option == 2) {
                int num1 = getNum(scanner);
                int sum = getSum(num1, scanner);
                print("La media es " + (sum / num1));

            } else if (option == 3) {
                print("Saliendo...");
            } else {
                print("Opción inválida");
            }

        } while (option != 3);
    }

    private static void print(String sum) {
        System.out.println(sum);
    }

    private static int getSum(int num1, Scanner scanner) {
        int sum = 0;
        for (int i = 0; i < num1; i++) {
            System.out.print("Introduce un número:");
            sum += scanner.nextInt();
            scanner.nextLine();
        }
        return sum;
    }

    private static int getSum(int num) {
        int sum = 0;
        for (int i = 1; i <= num; i++) {
            sum += i;
        }
        return sum;
    }

    private static int getNum(Scanner scanner) {
        int num;
        do {
            System.out.print("Introduce un entero positivo: ");
            num = scanner.nextInt();
            scanner.nextLine();
        } while (num <= 0);
        return num;
    }
}
