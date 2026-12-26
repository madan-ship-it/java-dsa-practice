package pattern.special_pattern;

import java.util.Scanner;

public class star_cross {
    public static void main(String[] args) {
        System.out.println("wap to print star cross pattern in java :");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n :");
       int n=sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
              if (i==j  || i+j==n+1) {
                System.out.print("* ");
              }else{
                System.out.print("  ");
              }
            }
            System.out.println();
        }
    }
}
