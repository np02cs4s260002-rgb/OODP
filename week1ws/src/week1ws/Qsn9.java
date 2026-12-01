package week1ws;

import java.util.Scanner;

public class Qsn9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = input.nextDouble();
        double area = Math.PI * radius * radius;
        System.out.println("Area: " + area);
        input.close();
    }
}