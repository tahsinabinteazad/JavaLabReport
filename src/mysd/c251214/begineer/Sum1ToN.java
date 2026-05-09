/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.begineer;
import java.util.Scanner;

public class Sum1ToN {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");

        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i++) {

            sum += i;

        }

        System.out.println("Sum = " + sum);

    }
}
