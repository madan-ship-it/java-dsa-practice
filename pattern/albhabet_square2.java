package pattern;

import java.util.Scanner;

public class albhabet_square2 {
    public static void main(String[] args) {
        System.out.println("wap to print alpahbet square2 pattern in java :");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows :");
        int row=sc.nextInt();
        System.out.println("Enter columns ");
        int col=sc.nextInt();

        for(int i=1;i<=row;i++){
            for(int j=1;j<=col;j++){
                System.out.print((char)(j+96)+" ");
            }
            System.out.println();
        }
    }
}
