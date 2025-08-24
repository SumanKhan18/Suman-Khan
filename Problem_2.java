// Problem-2.java

import java.util.Scanner;

public class Problem_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n * 2; i += 2) {
            System.out.print(i + " ");
        }
        sc.close();
    }
}
