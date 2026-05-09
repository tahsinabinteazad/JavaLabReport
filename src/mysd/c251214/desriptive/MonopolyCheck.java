/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;
import java.util.Scanner;

public class MonopolyCheck {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int P, Q, R, S;

        System.out.print("Enter profit of company A, P: ");
        P = sc.nextInt();

        System.out.print("Enter profit of company B, Q: ");
        Q = sc.nextInt();

        System.out.print("Enter profit of company C, R: ");
        R = sc.nextInt();

        System.out.print("Enter profit of company D, S: ");
        S = sc.nextInt();

        if ((P > (Q + R + S))
                || (Q > (R + S + P))
                || (R > (S + P + Q))
                || (S > (P + Q + R))) {

            System.out.println("There is a monopoly");

        } else {

            System.out.println("There is no monopoly");
        }
    }
}
