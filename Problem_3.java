// Problem-3.java

import java.util.Scanner;

public class Problem_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int count = 0;
        for (int i = 1; count < n; i += 2) {
            System.out.print(i + " ");
            count++;
        }

        if (n % 2 == 0) {
            // For even input, remove last printed number
            System.out.println("\b\b "); // just formatting purpose
        }
        sc.close();
    }
}
