package day5;
import java.util.Arrays;

public class anagram {
    public static void main(String[] args) {
        String first = "listen";
        String second = "silent";

        first = first.toLowerCase();
        second = second.toLowerCase();

        char[] a = first.toCharArray();
        char[] b = second.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("it is Anagram");
        } else {
            System.out.println("it is Not anagram");
        }
    }
}