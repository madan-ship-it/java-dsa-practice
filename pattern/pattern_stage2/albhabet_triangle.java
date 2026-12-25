package pattern.pattern_stage2;

import java.util.Scanner;

public class albhabet_triangle {
    public static void main(String[] args) {
        System.out.println("wap to print albhabet triangle in java : ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows :");
        int row=sc.nextInt();
        for(int i=1;i<=row;i++){
            for(int j=1;j<=i;j++){
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }
    }
}
