/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.begineer;
import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");

        double a = sc.nextDouble();
        double b = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");

        char op = sc.next().charAt(0);

        switch (op) {

            case '+' -> System.out.println("Result = " + (a + b));

            case '-' -> System.out.println("Result = " + (a - b));

            case '*' -> System.out.println("Result = " + (a * b));

            case '/' -> {
                if (b != 0) {
                    System.out.println("Result = " + (a / b));
                } else {
                    System.out.println("Cannot divide by zero");
                }
            }

            default -> System.out.println("Invalid operator");
        }

    }
}
