package pattern.pattern_stage3;

import java.util.Scanner;

public class albhabet_triangle_horizontally_flipped {
    public static void main(String[] args) {
        System.out.println("wap to print albhabet_triangle_horizontally_flipped in java : ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n :");
        int n=sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n+1-i;j++){
                System.out.print((char)(j+96)+" ");
            }
            System.out.println();
        }
    }
}
