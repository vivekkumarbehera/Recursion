package Pratice;

import java.util.HashSet;

public class SecondElementFirstOccuer {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 1, 2, 4, 5};
        System.out.println(Second(arr));
    }
    public static int Second(int[] arr){
        HashSet<Integer> h = new HashSet<>();
        for(int num : arr){
            if(h.contains(num)){
                return num;
            }
            h.add(num);
        }
        return -1;
    }
}
