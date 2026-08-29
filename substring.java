
package day5;
import java.util.Scanner;
public class substring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String str = sc.nextLine();

        if (str.contains("abcd")) {
            System.out.println("Substring is present in the given string: " + str);
        } else {
            System.out.println("Substring is not present in the given string: " + str);
        }

        sc.close();
    }
}