import java.util.Scanner;

public class PrintReverseNumber {// return reverse of a number
    public static int reverseNumber(int n){
        int rev=0;
        int count=0;
        while(n>0){
            int rem=n%10;
            rev=rev*10+rem;
            n/=10;
            count++;
        }
        return rev;
    }
    public static void main(String arge[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter n : ");
        int num=sc.nextInt();
        System.out.println("Reverse of n is : "+reverseNumber(num));
    }
}
