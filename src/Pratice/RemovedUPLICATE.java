package Pratice;

import java.util.Arrays;
import java.util.HashSet;

public class RemovedUPLICATE {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 4, 4, 5};
        remove(arr);

    }
    public static void remove(int[] nums){
        int count = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int num :  nums){
            if(set.contains(num)){
                continue;
            }
            set.add(num);
            System.out.print(num + " ");
            count ++;
        }
        System.out.println(count);

    }
}
