
package day5;

public class dup {
    public static void main(String[] args) {
        String text = "programming";

        for (int i = 0; i < text.length(); i++) {
            int count = 1;

            // Avoid printing the same duplicate again
            boolean alreadyChecked = false;

            for (int k = 0; k < i; k++) {
                if (text.charAt(i) == text.charAt(k)) {
                    alreadyChecked = true;
                    break;
                }
            }

            if (alreadyChecked) {
                continue;
            }

            for (int j = i + 1; j < text.length(); j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    count++;
                }
            }

            if (count > 1) {
                System.out.println(text.charAt(i) + " occurs " + count + " times");
            }
        }
    }
}