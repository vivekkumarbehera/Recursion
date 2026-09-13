package Pratice;

public class MovesZero {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};

        moveszero(arr);

        for (int n : arr) {
            System.out.print(n + " ");
        }
    }

    public static void moveszero(int nums[]) {
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[j] = nums[i];
                j++;
            }
        }
        while (j < nums.length) {
            nums[j] = 0;
            j++;
        }
    }
}