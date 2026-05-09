/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;
import java.util.Scanner;

public class NotebookCount {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double N;

        System.out.print("Enter kg of pulp, N: ");

        N = sc.nextDouble();

        double total = N * 10;

        System.out.println("Number of notebook = " + (int) Math.floor(total));
    }
}
