package Pratice;

import java.util.HashSet;

public class SearchElementInArr {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;
        int f[] = {7,3,5,2,1};
        System.out.println(solve(a,b,f));
    }
    public static String solve(int N, int X, int[] A) {
        for (int num : A){
            if(num == N && num == X){
                return "Yes";
            }
        }
        return "NO";
    }
}
