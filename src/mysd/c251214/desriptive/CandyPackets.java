/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;
import java.util.Scanner;

public class CandyPackets {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N, X;

        System.out.print("Enter number of children, N: ");
        N = sc.nextInt();

        System.out.print("Already has number of candies, X: ");
        X = sc.nextInt();

        double candyPacketNo = (double) (N - X) / 4;

        System.out.println("Minimum number of candy packets = "
                + Math.ceil(candyPacketNo));
    }
}