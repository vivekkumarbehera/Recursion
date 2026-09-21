package NumberPrograms;

public class SumOfDigits {
    public static void main(String[] args) {

    }
    public static int num(int n){
        int sum = 0 ;
        while(n >0 ){
            int t = n % 10 ;
            sum += t;
            n = n /10;
        }
        return sum;
    }
}
