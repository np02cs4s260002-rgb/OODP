package week1ws;

import java.util.Scanner;

public class Qsn10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();
        System.out.print("Enter price per item: ");
        double price = input.nextDouble();
        double total = quantity * price;
        System.out.println("Total cost: " + total);
        input.close();
    }
}