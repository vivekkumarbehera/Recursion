package NumberPrograms;

public class FindMaxmNumber {
    public static void main(String[] args) {
        int arr[] = {4,7,6,3,1};
        ArrayMax(arr);
    }
    public static void ArrayMax(int arr[]){
        int max = Integer.MIN_VALUE;
        for(int n : arr){
            if(n > max){
                max = n;
            }
        }
        System.out.print(max);
    }
}
