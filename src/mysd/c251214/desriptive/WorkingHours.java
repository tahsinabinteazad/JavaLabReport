/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;
import java.util.Scanner;

public class WorkingHours {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x, y;

        System.out.print("Enter working hour per day, X: ");
        x = sc.nextInt();

        System.out.print("Enter working hour on Wednesday, Y: ");
        y = sc.nextInt();

        int total = (x * 4) + y;

        System.out.println("total number of working hours in one week = " + total);
    }
}
