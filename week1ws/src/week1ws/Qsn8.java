package week1ws;

import java.util.Scanner;

public class Qsn8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first integer: ");
        int first = input.nextInt();
        System.out.print("Enter the second integer: ");
        int second = input.nextInt();

        System.out.println("Addition: " + (first + second));
        System.out.println("Subtraction: " + (first - second));
        System.out.println("Multiplication: " + (first * second));
        if (second != 0) {
            System.out.println("Division: " + ((double) first / second));
        } else {
            System.out.println("Division: cannot divide by zero");
        }
        input.close();
    }
}