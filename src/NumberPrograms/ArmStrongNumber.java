package NumberPrograms;

public class ArmStrongNumber {
    public static void main(String[] args) {

        System.out.println(ArmStrong(153));
        System.out.println(ArmStrong(123));
    }

    public static boolean ArmStrong(int num) {

        int original = num;
        int count = 0;
        int sum = 0;

        // Count digits
        while (num > 0) {
            int rem = num % 10;
            count++;
            num = num / 10;
        }
        num = original;

        // Calculate sum of powers
        while (num > 0) {
            int rem2 = num % 10;
            sum += Math.pow(rem2, count);
            num = num / 10;
        }

        return sum == original;
    }
}