package Pratice;

public class VeryCommon {
    public static void main(String[] args) {
        int[] arr = {2, 3, 2, 4, 3, 2, 5};
        int num = 0;

        for (int n : arr) {
            num = num ^ n;
        }

        System.out.println(num);
    }
}
