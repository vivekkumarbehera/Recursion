package Pratice;

public class TwoSum {
    public static void main(String[] args) {
    int arr[]={2, 7, 11, 15};
    int target = 9;
    twosum(arr,target);
    }
    public static void twosum(int []arr,int target){
        int low = 0;
        int high = arr.length-1;
        while(low<high) {
            if(arr[low]+arr[high]==target){
                System.out.print(low +" "+ high);
                return;
            }
            if(arr[low] + arr[high] < target){
                low++;
            }
            high--;
        }
    }
}
