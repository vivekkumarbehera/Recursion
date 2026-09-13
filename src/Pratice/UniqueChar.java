package Pratice;

public class UniqueChar {
    public static void main(String[] args) {
        Un("aaabcc");
    }

    public static void Un(String s) {

        char c[] = s.toCharArray();

        for (int i = 0; i < c.length; i++) {

            int frequency = 0;

            for (int j = 0; j < c.length; j++) {

                if (c[i] == c[j]) {
                    frequency++;
                }
            }

            if (frequency == 1) {
                System.out.println(c[i]);
            }
        }
    }
}