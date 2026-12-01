package week1ws;

import java.util.Scanner;

public class Qsn5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter side length: ");
        double side = input.nextDouble();
        double area = side * side;
        System.out.println("Area: " + area);
        input.close();
    }
}