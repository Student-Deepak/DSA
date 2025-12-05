import java.util.Scanner;

public class checklowercase{
    public static int lowercase(String str){
        int count=0;
        for(int i=0;i<str.length();i++){
            
            if((str.charAt(i)==str.toLowerCase().charAt(i))&&(str.charAt(i)!=' ')){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string to calculate the how many lower case letters are available ");
        String str=sc.nextLine();
        System.out.println(lowercase(str));
    }
}