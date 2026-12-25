package pattern.special_pattern;

import java.util.Scanner;

public class star_plus {
    public static void main(String[] args) {
        System.out.println("wap to print starplus pattern in java  when n is odd   :  ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows :");
        int row=sc.nextInt();
        System.out.println("Enter colunms :");
        int col=sc.nextInt();

        for(int i=1;i<=row;i++){
            for(int j=1;j<=col;j++){
                if (i==row/2+1 || j==col/2+1) {
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }

            }
            System.out.println();
        }
    }
}
