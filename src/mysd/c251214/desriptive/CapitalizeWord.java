/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;
import java.util.*;

public class CapitalizeWord {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the word:");

        String word = sc.next();

        if (word.length() > 0) {

            char first = Character.toUpperCase(word.charAt(0));

            String result = first + word.substring(1);

            System.out.println(result);
        }
    }
}