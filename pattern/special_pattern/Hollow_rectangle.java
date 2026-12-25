package pattern.special_pattern;

import java.util.Scanner;

public class Hollow_rectangle {
    public static void main(String[] args) {
        System.out.println("wap to print hollow rectangle in java :");
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter row :");
        int row=sc.nextInt();
        System.out.println("Enter colunms :");
        int col=sc.nextInt();

        for(int i=1;i<=row;i++){
            for(int j=1;j<=col;j++){
                if (i==1 || i==row || j==1 || j==col) {
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
