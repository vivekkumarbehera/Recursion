package Pratice;

import java.util.HashSet;

public class Duplicate {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,2};
        System.out.println(duplicate(arr));

    }
    public static boolean duplicate(int nums[]){

        HashSet<Integer> s = new HashSet<>();
        for(int n : nums){
            if(s.contains(n)){
                return true;
            }
            s.add(n);
        }
        return false;
    }
}
