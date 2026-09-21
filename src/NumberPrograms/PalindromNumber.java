package NumberPrograms;

public class PalindromNumber {
    public static void main(String[] args) {
        int num = 121;
        System.out.println(IsPalindrom(num));
    }
    public static  boolean IsPalindrom(int number){
        int original = number;
        int rev = 0;
        while(number > 0){
            int temp = number % 10;
            rev=rev*10+temp;
            number = number/10;
        }
        return rev==original;
    }
}
