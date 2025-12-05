public class printSumNaturalNumbers {
    public static int printSum(int n){
        // return sum of n natural numbers
        int sum=0;
        for(int i=1;i<=n;i++){
            sum+=i;
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(printSum(5));//method call
    }
}
