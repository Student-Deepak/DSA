import java.util.Scanner;
public class EnterMultipleOf10 {
    public static void isMultipleOf10(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number muliple of 10");
        int n=sc.nextInt();
        while(n%10==0){// print entered number while the number is given by user is multiple of 10
            System.out.println("Number is : "+n);
            System.out.println("enter the number multiple of 10");
            n=sc.nextInt();
        }
        System.out.println("You are not enter the multiple of 10 "+n);
    }
    public static void printMultipleOf10(){// same output as giver above method 
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("enter the multiple of 10");
            int n=sc.nextInt();
            if(n%10==0){
                System.out.println("you entered : ");
            }
            else{
                break;
            }
        }
    }
    public static void main(String[] args) {
        // isMultipleOf10();
        printMultipleOf10();
    }
}
