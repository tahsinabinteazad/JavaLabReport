/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;
import java.util.Scanner;

public class TopicCheck {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char x;

        System.out.print("Enter topic name, X: ");

        x = sc.next().charAt(0);

        if (x == 'A' || x == 'B' || x == 'C') {

            System.out.println("Yes");

        } else {

            System.out.println("No");
        }
    }
}
