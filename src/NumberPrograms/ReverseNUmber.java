package NumberPrograms;

public class ReverseNUmber {
    public static void main(String[] args) {

    }
    public static int reverse(int num){
        int rev = 0;
        while(num > 0){
            int temp = num % 10 ;
            rev = rev * 10 + temp;
            num = num / 10;
        }
        return rev;
    }
}
