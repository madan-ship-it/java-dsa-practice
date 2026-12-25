package pattern.pattern_stage2;
import java.util.Scanner;

public class star_triangle {
 public static void main(String[] args) {
    System.out.println("wap to print star triangle in java : ");
    Scanner sc = new Scanner(System.in);
    System.out.println("Ente rows :");
    int row=sc.nextInt();

    for(int i=0;i<=row;i++){
        for(int j=1;j<=i;j++){
System.out.print("* ");
        }
        System.out.println();
    }
 }   
}
