package pattern;

import java.util.Scanner;

public class Alphabet_square {
    public static void main(String[] args) {
        System.out.println("wap to print alphabet square pattern in java :");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows :");
        int row=sc.nextInt();
        System.out.println("Enter cols :");
        int col=sc.nextInt();

        for(int i=1;i<=row;i++){
            for(int j=1;j<=col;j++){
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }
    }
}
