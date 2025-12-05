public class PrintSumOfPrimeNumbers {

    public static boolean isPrime(int n){  // return true when the number is prime otherwise return false
        boolean flag=true;
        for(int i=2;i<=(int)Math.sqrt(n);i++){
            if(n%i==0){
                flag=false;
                break;
            }
        }
        return flag;
    }
    public static int printSum(int n){// return the sum of prime numbers 
        int sum=0;
        for(int i=2;i<n;i++){
            if(isPrime(i)){// call the method isPrime if is prime true the it will be added to sum
                sum+=i;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(printSum(10));// call printSum method
    }
}
