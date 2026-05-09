/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;
import java.util.*;

public class AssignmentTime {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x;

        System.out.print("Enter assignment starting time, x : ");

        x = sc.nextInt();

        if (x + 3 <= 10) {

            System.out.println("Can complete all assignments");

        } else {

            System.out.println("Can not complete all assignments");
        }
    }
}