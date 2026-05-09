
package mysd.c251214.desriptive;
import java.util.*;

public class FindB {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter A and C:");

        int A = sc.nextInt();
        int C = sc.nextInt();

        if ((A + C) % 2 == 0) {

            System.out.println("Yes, B exists: " + (A + C) / 2);

        } else {

            System.out.println("No integer B exists");
        }
    }
}
