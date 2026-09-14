package Pratice;

public class BinarySearch {
    public static void main(String[] args) {

    }
    public static int binnarySerach(int arr[],int target){
        int low =0;
        int high = arr.length-1;
        while (low <= high){
            int mid = (low +  (high-low))/2;
            if(arr[mid] == target){
                return mid;
            } else if (arr[mid] < target) {
                low = mid +1;
            }
            else {
                high = mid -1;
            }
        }
        return -1;
    }
}
