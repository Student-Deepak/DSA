import java.util.*;
public class PrintSquarePattern { // Print square pattern method
    public static void squarePattern(int n){
        for(int i=1;i<=n;i++){ //  for row
            for(int j=1;j<=n;j++){// for column
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of square n: ");
        int range=sc.nextInt();
        squarePattern(range);
    }
}
