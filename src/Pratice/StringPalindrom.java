package Pratice;

public class StringPalindrom {
    public static void main(String[] args) {
        String s="madam";
        boolean result = Sp(s);

        System.out.println("Is Palindrome: " + result);
    }
    public static boolean Sp(String s){
        String b = "";
        char c[] = s.toCharArray();
        for (int i = c.length-1 ; i <= 0;i --){
             b= b+c[i];
        }
        return s.equals(b);
    }
}
