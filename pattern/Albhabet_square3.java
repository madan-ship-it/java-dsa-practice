package pattern;

import java.util.Scanner;

public class Albhabet_square3 {
    public static void main(String[] args) {
        System.out.println("wap to print albhabet square3 pattern in java :");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows :");
        int row=sc.nextInt();
        System.out.println("Enter colunms :");
        int col=sc.nextInt();

        for(int i=1;i<=row;i++){
            for(int j=1;j<=col;j++){
                System.out.print((char)(i+64)+" ");
            }
            System.out.println();
        }
    }
}
