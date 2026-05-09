/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;

import java.util.*;

public class AverageCheck {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the numbers");

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        double avg = (A + B) / 2.0;

        if (avg > C)
            System.out.println("Yes");

        else
            System.out.println("No");
    }
}