package Pratice;

public class KadansAlgorithim {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        KaddanesAlgo(arr);
    }
    public static void KaddanesAlgo(int[] num){
        int sum =0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < num.length ; i++) {
            sum = sum + num[i];
            if(sum > max){
                max = sum;
                System.out.print(num[i] + " , ");
            }
            if(sum < 0){
                sum = 0;
            }
        }
        System.out.println(max);
    }
}
