/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysd.c251214.desriptive;

import java.util.*;

public class WordShortener {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the word:");

        String word = sc.next();

        if (word.length() > 10) {

            System.out.println("" + word.charAt(0)
                    + (word.length() - 2)
                    + word.charAt(word.length() - 1));

        } else {

            System.out.println(word);
        }
    }
}
