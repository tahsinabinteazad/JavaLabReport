/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;

import java.util.*;

public class SubscriptionCost {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, x;

        System.out.print("Enter number of friends in the group, n : ");
        n = sc.nextInt();

        System.out.print("Enter the cost of one IIUC-TV subscription, x : ");
        x = sc.nextInt();

        double subscriptionNo;
        double total;

        subscriptionNo = (double) n / 6;

        total = Math.ceil(subscriptionNo) * x;

        System.out.println("Minimum total cost of " + n + " friends " + total);
    }
}
