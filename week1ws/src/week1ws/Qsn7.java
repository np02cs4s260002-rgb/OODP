package week1ws;

import java.util.Scanner;

public class Qsn7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter principal: ");
        double principal = input.nextDouble();
        System.out.print("Enter annual rate (percent): ");
        double rate = input.nextDouble();
        System.out.print("Enter time (years): ");
        double time = input.nextDouble();

        double interest = principal * rate * time / 100.0;
        System.out.println("Simple interest: " + interest);
        input.close();
    }
}