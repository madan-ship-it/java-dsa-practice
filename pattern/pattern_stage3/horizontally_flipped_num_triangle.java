package pattern.pattern_stage3;

import java.util.Scanner;

public class horizontally_flipped_num_triangle {
    public static void main(String[] args) {
        System.out.println("wap to print horizontally_flipped_num_triangle in java ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n :");
        int n=sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n+1-i;j++){
                   System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
