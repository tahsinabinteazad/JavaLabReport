/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;

import java.util.Scanner;

public class WaterFilling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int B1, B2, B3;

        System.out.print("Enter B1: ");
        B1 = sc.nextInt();

        System.out.print("Enter B2: ");
        B2 = sc.nextInt();

        System.out.print("Enter B3: ");
        B3 = sc.nextInt();

        if ((B1 == 0 && B2 == 0)
                || (B2 == 0 && B3 == 0)
                || (B3 == 0 && B1 == 0)) {

            System.out.println("Water filling time");

        } else {

            System.out.println("Not now");
        }
    }
}
