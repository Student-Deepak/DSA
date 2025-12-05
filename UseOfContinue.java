import java.util.*;
public class UseOfContinue {
    public static void printN_NaturalNumbers(int n){
       
        for(int i=1;i<=n;i++){
            if(i==3){// 3 never write it will skip by continue 
                continue;
            }
            else{
                System.out.print(i+"  ");
            }
        }
    }
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("enter the number how many natural numbers you want to print");
         int n=sc.nextInt();
         printN_NaturalNumbers(n);
    }
}
