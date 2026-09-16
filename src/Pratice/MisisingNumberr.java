package Pratice;

import static java.lang.Math.abs;

public class MisisingNumberr {
    public static void main(String[] args) {
    int[] arr={1,2,4,5,6};
    int sum =0;
    int n = arr.length-1;
    for(int nu:arr){
        sum += nu;
    }
    int expected = (arr[n]*(arr[n]+1))/2;
        System.out.println(abs(expected - sum));
    }
}
