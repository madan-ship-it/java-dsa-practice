package pattern.special_pattern;

import java.util.Scanner;

public class odd_nmber_triangle {
    public static void main(String[] args) {
        System.out.println("wap to print odd number triangle in java :");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n :");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            int num = 1;

            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num += 2;
            }
            System.out.println();
        }
    }
}