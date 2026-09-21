package NumberPrograms;

public class CountDigits {
    public static void main(String[] args) {
        System.out.println(countDig(12345));

    }
    public static int countDig(int num){
        int count = 0;
        while(num > 0){
            int temp = num % 10;
            count ++;
            num = num / 10;
        }
        return count;
    }
}
