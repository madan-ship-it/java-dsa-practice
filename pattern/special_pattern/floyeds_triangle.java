package pattern.special_pattern;

import java.util.Scanner;

public class floyeds_triangle {
    public static void main(String[] args) {
        System.out.println("wap tp print floyed's triangle in java :");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n :");
        int n=sc.nextInt();
        int num=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
            System.out.print(num+" ");
            num++;
            }
            System.out.println();
        }
    }
}
